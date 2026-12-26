package com.example.data.cloud

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.example.data.model.CareerRecommendationResult
import com.example.data.model.GovtJobInfo
import com.example.data.model.PaperComparisonResult
import com.example.core.safeFirebaseAuth
import com.google.firebase.FirebaseApp
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

@Keep
@IgnoreExtraProperties
data class CloudBookmarkedJob(
    @DocumentId val id: String = "",
    val userId: String = "",
    val jobId: String = "",
    val title: String = "",
    val category: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudCareerPlan(
    @DocumentId val id: String = "",
    val userId: String = "",
    val focusGoal: String = "",
    val qualifications: List<String> = emptyList(),
    val profileSummary: String = "",
    val topPaths: List<String> = emptyList(),
    val nextSteps: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudPaperAnalysis(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val sourceNames: List<String> = emptyList(),
    val overview: String = "",
    val topTopics: List<String> = emptyList(),
    val topQuestions: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class CloudSyncRepository(private val db: FirebaseFirestore?) {
    constructor(context: Context) : this(
        runCatching {
            val appContext = context.applicationContext
            if (FirebaseApp.getApps(appContext).isNotEmpty()) {
                FirebaseFirestore.getInstance(
                    appContext.getString(R.string.firestore_database_id)
                )
            } else {
                null
            }
        }.getOrNull()
    )

    private val auth get() = safeFirebaseAuth()

    private fun requireDb(): FirebaseFirestore =
        db ?: throw IllegalStateException("Cloud sync is unavailable in this build (google-services.json not configured).")

    private fun requireUserId(): String =
        auth?.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")

    suspend fun upsertUserProfile(
        displayName: String,
        qualifications: List<String>
    ): Result<Unit> {
        var docPath = "users/${auth?.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("users").document(uid)
            docPath = ref.path
            val snapshot = ref.get().await()
            val safeName = displayName.trim().take(80)
            val safeQuals = qualifications.take(25)
            if (snapshot.exists()) {
                ref.update(
                    mapOf(
                        "displayName" to safeName,
                        "selectedQualifications" to safeQuals,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "displayName" to safeName,
                        "selectedQualifications" to safeQuals,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeBookmarkedJobIds(): Flow<Set<String>> = flow {
        val firestore = db
        val uid = auth?.currentUser?.uid
        if (firestore == null || uid.isNullOrBlank()) {
            emit(emptySet())
            return@flow
        }
        val path = "users/$uid/bookmarkedJobs"
        emitAll(
            firestore.collection("users").document(uid).collection("bookmarkedJobs")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CloudBookmarkedJob::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).map { it.jobId.ifBlank { it.id } }.toSet()
                }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    if (auth?.currentUser?.uid == uid) {
                        handleFirestoreError(fsErr ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun setJobBookmarked(job: GovtJobInfo, bookmarked: Boolean): Result<Unit> {
        var docPath = "users/${auth?.currentUser?.uid ?: "unauthenticated"}/bookmarkedJobs/${job.id}"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("users").document(uid)
                .collection("bookmarkedJobs").document(job.id)
            docPath = ref.path
            if (bookmarked) {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "jobId" to job.id.take(80),
                        "title" to job.title.take(160),
                        "category" to job.category.take(80),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.delete().await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, if (bookmarked) OperationType.CREATE else OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveCareerPlanSummary(
        qualifications: List<String>,
        focusGoal: String,
        result: CareerRecommendationResult
    ): Result<Unit> {
        var docPath = "users/${auth?.currentUser?.uid ?: "unauthenticated"}/careerPlans"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("users").document(uid).collection("careerPlans").document()
            docPath = ref.path
            val topPathTitles = (result.bestFitPaths + result.govtExamMatches + result.higherEducationOptions)
                .map { it.title }
                .distinct()
                .take(20)
            ref.set(
                mapOf(
                    "userId" to uid,
                    "focusGoal" to focusGoal.take(80),
                    "qualifications" to qualifications.take(25),
                    "profileSummary" to result.profileSummary.take(2000).ifBlank { "Career roadmap" },
                    "topPaths" to topPathTitles,
                    "nextSteps" to result.immediateNextSteps.take(15),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun savePaperAnalysisSummary(
        title: String,
        sourceNames: List<String>,
        result: PaperComparisonResult
    ): Result<Unit> {
        var docPath = "users/${auth?.currentUser?.uid ?: "unauthenticated"}/paperAnalyses"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("users").document(uid).collection("paperAnalyses").document()
            docPath = ref.path
            ref.set(
                mapOf(
                    "userId" to uid,
                    "title" to title.take(160).ifBlank { "Paper Comparison" },
                    "sourceNames" to sourceNames.take(20),
                    "overview" to result.overview.take(2000).ifBlank { "Comparison completed." },
                    "topTopics" to result.mostAskedTopics.map { it.topic }.take(30),
                    "topQuestions" to result.mostAskedQuestions.map { it.question }.take(30),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    // --- Collaborative Study Groups & Shared Decks ---
    fun observeMyStudyGroups(): Flow<List<CloudStudyGroup>> = flow {
        val firestore = db
        val uid = auth?.currentUser?.uid
        if (firestore == null || uid.isNullOrBlank()) {
            emit(emptyList())
            return@flow
        }
        val path = "studyGroups"
        emitAll(
            firestore.collection(path)
                .whereArrayContains("memberIds", uid)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CloudStudyGroup::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    if (auth?.currentUser?.uid == uid) {
                        handleFirestoreError(fsErr ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun createStudyGroup(name: String, joinCode: String): Result<CloudStudyGroup> {
        val code = joinCode.trim().uppercase().replace(Regex("[^A-Z0-9_-]"), "").take(16)
        val docPath = "studyGroups/$code"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            if (code.length < 4) throw IllegalArgumentException("Join code must be at least 4 characters.")
            val ref = firestore.collection("studyGroups").document(code)
            val existing = ref.get().await()
            if (existing.exists()) throw IllegalStateException("Join code '$code' is already taken. Try another code.")
            val cleanName = name.trim().take(80)
            ref.set(
                mapOf(
                    "name" to cleanName,
                    "joinCode" to code,
                    "ownerId" to uid,
                    "memberIds" to listOf(uid),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(
                CloudStudyGroup(
                    id = code,
                    name = cleanName,
                    joinCode = code,
                    ownerId = uid,
                    memberIds = listOf(uid)
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun joinStudyGroupByCode(rawCode: String): Result<String> {
        val code = rawCode.trim().uppercase().replace(Regex("[^A-Z0-9_-]"), "").take(16)
        val docPath = "studyGroups/$code"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("studyGroups").document(code)
            val snapshot = ref.get().await()
            if (!snapshot.exists()) throw IllegalStateException("No study group found with code '$code'.")
            val currentMembers = (snapshot.get("memberIds") as? List<*>)
                ?.filterIsInstance<String>()
                .orEmpty()
            if (uid in currentMembers) {
                return Result.success(snapshot.getString("name") ?: code)
            }
            ref.update(
                mapOf(
                    "memberIds" to (currentMembers + uid),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(snapshot.getString("name") ?: code)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun leaveStudyGroup(groupId: String): Result<Unit> {
        val docPath = "studyGroups/$groupId"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val ref = firestore.collection("studyGroups").document(groupId)
            val snap = ref.get().await()
            val ownerId = snap.getString("ownerId")
            val members = (snap.get("memberIds") as? List<*>)
                ?.filterIsInstance<String>()
                .orEmpty()
            if (ownerId == uid && members.size <= 1) {
                ref.delete().await()
            } else {
                val updated = members.filterNot { it == uid }
                if (updated.isEmpty()) ref.delete().await()
                else ref.update(mapOf("memberIds" to updated, "updatedAt" to FieldValue.serverTimestamp())).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeSharedDecks(groupId: String): Flow<List<CloudSharedDeck>> = flow {
        val firestore = db
        val uid = auth?.currentUser?.uid
        if (firestore == null || uid.isNullOrBlank() || groupId.isBlank()) {
            emit(emptyList())
            return@flow
        }
        val path = "studyGroups/$groupId/sharedDecks"
        emitAll(
            firestore.collection("studyGroups").document(groupId).collection("sharedDecks")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CloudSharedDeck::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val fsErr = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsErr == null && error is CancellationException) throw error
                    if (auth?.currentUser?.uid == uid) {
                        handleFirestoreError(fsErr ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun shareDeckToGroup(
        groupId: String,
        title: String,
        subject: String,
        cards: List<Map<String, String>>
    ): Result<Unit> {
        val docPath = "studyGroups/$groupId/sharedDecks"
        return try {
            val firestore = requireDb()
            val uid = requireUserId()
            val authorName = (auth?.currentUser?.displayName ?: auth?.currentUser?.email ?: "Scholar").take(80)
            val safeCards = cards.take(40)
            if (safeCards.isEmpty()) throw IllegalStateException("Cannot share an empty deck.")
            firestore.collection("studyGroups").document(groupId).collection("sharedDecks").document()
                .set(
                    mapOf(
                        "authorId" to uid,
                        "authorName" to authorName,
                        "title" to title.trim().take(120).ifBlank { "Shared Deck" },
                        "subject" to subject.trim().take(60).ifBlank { "General" },
                        "cards" to safeCards,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteSharedDeck(groupId: String, deckId: String): Result<Unit> {
        val docPath = "studyGroups/$groupId/sharedDecks/$deckId"
        return try {
            val firestore = requireDb()
            requireUserId()
            firestore.collection("studyGroups").document(groupId).collection("sharedDecks").document(deckId)
                .delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}

@Keep
@IgnoreExtraProperties
data class CloudStudyGroup(
    @DocumentId val id: String = "",
    val name: String = "",
    val joinCode: String = "",
    val ownerId: String = "",
    val memberIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudSharedDeck(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val title: String = "",
    val subject: String = "",
    val cards: List<Map<String, String>> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
