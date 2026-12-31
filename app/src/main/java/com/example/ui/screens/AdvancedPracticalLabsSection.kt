package com.example.ui.screens

import android.database.sqlite.SQLiteDatabase
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.CetOfflineHubStore
import com.example.core.DocumentExporter
import kotlinx.coroutines.delay
import java.util.Locale

private fun createSandboxDb(): SQLiteDatabase? = runCatching {
    val db = SQLiteDatabase.create(null)
    db.execSQL("CREATE TABLE students (id INTEGER PRIMARY KEY, name TEXT, city TEXT, marks INTEGER);")
    db.execSQL("CREATE TABLE courses (code TEXT PRIMARY KEY, title TEXT, credits INTEGER);")
    db.execSQL("CREATE TABLE enrollments (sid INTEGER, ccode TEXT, grade TEXT);")
    db.execSQL("CREATE TABLE library_books (acc_no TEXT PRIMARY KEY, title TEXT, author TEXT, ddc TEXT, copies INTEGER);")
    db.execSQL("INSERT INTO students VALUES (1,'Aarav Sharma','Jaipur',88),(2,'Meera Jain','Kota',92),(3,'Rohan Verma','Udaipur',74),(4,'Pooja Singh','Jodhpur',81),(5,'Karan Rathore','Ajmer',69);")
    db.execSQL("INSERT INTO courses VALUES ('PG101','C Programming',4),('PG102','DBMS & SQL',4),('PG103','DSA & OS',4),('BL01','Library Society',4);")
    db.execSQL("INSERT INTO enrollments VALUES (1,'PG101','A'),(1,'PG102','A+'),(2,'PG102','A+'),(2,'BL01','A'),(3,'PG101','B'),(4,'PG103','A'),(5,'PG102','B+');")
    db.execSQL("INSERT INTO library_books VALUES ('AC-101','Five Laws of Library Science','Ranganathan, S.R.','020',5),('AC-102','Prolegomena to Library Classification','Ranganathan, S.R.','025.4',3),('AC-103','Let Us C','Kanetkar, Yashavant','005.13',7),('AC-104','Database System Concepts','Silberschatz, A.','005.74',4);")
    db
}.getOrNull()

@Composable
fun AdvancedPracticalLabsSection(
    hubStore: CetOfflineHubStore,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var mode by remember { mutableStateOf("SQLite") } // SQLite, BLIS, Typing

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().widthIn(max = 780.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("PRO PRACTICAL LABS • 100% OFFLINE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("SQLite Sandbox • BLIS Card Builder • Pro Typing", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = mode == "SQLite",
                                onClick = { mode = "SQLite" },
                                label = { Text("SQLite Lab") },
                                leadingIcon = { Icon(Icons.Rounded.Code, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                modifier = Modifier.testTag("prolab_sqlite_tab")
                            )
                            FilterChip(
                                selected = mode == "BLIS",
                                onClick = { mode = "BLIS" },
                                label = { Text("BLIS Cards") },
                                leadingIcon = { Icon(Icons.Rounded.LibraryBooks, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                modifier = Modifier.testTag("prolab_blis_tab")
                            )
                            FilterChip(
                                selected = mode == "Typing",
                                onClick = { mode = "Typing" },
                                label = { Text("Pro Typing") },
                                leadingIcon = { Icon(Icons.Rounded.Keyboard, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                modifier = Modifier.testTag("prolab_typing_tab")
                            )
                        }
                    }
                }
            }

            item {
                when (mode) {
                    "SQLite" -> SqliteSandboxCard(onShowMessage)
                    "BLIS" -> BlisCatalogueBuilderCard(onShowMessage)
                    else -> ProLdcTypingCard(hubStore, onShowMessage)
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SqliteSandboxCard(onShowMessage: (String) -> Unit) {
    val db = remember { createSandboxDb() }
    DisposableEffect(Unit) { onDispose { runCatching { db?.close() } } }

    var sql by remember {
        mutableStateOf("SELECT s.name, s.city, c.title, e.grade\nFROM students s\nINNER JOIN enrollments e ON s.id = e.sid\nINNER JOIN courses c ON e.ccode = c.code\nORDER BY s.marks DESC;")
    }
    var columns by remember { mutableStateOf<List<String>>(emptyList()) }
    var rows by remember { mutableStateOf<List<List<String>>>(emptyList()) }
    var statusMsg by remember {
        mutableStateOf(
            if (db != null) "Tables: students, courses, enrollments, library_books"
            else "In-memory SQLite unavailable on this device."
        )
    }
    var isError by remember { mutableStateOf(db == null) }

    fun executeQuery() {
        val activeDb = db ?: run {
            isError = true
            statusMsg = "In-memory SQLite unavailable on this device."
            return
        }
        runCatching {
            val clean = sql.trim()
            if (clean.uppercase(Locale.US).startsWith("SELECT") || clean.uppercase(Locale.US).startsWith("PRAGMA")) {
                activeDb.rawQuery(clean, null).use { c ->
                    val cols = c.columnNames.toList()
                    val data = mutableListOf<List<String>>()
                    while (c.moveToNext() && data.size < 50) {
                        data.add((cols.indices).map { i -> c.getString(i) ?: "NULL" })
                    }
                    columns = cols
                    rows = data
                    statusMsg = "${data.size} row(s) returned."
                    isError = false
                }
            } else {
                activeDb.execSQL(clean)
                columns = emptyList()
                rows = emptyList()
                statusMsg = "Statement executed successfully."
                isError = false
            }
        }.onFailure {
            isError = true
            statusMsg = "SQL Error: ${it.localizedMessage}"
            columns = emptyList()
            rows = emptyList()
        }
    }

    LaunchedEffect(Unit) { if (db != null) executeQuery() }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("REAL IN-MEMORY SQLITE SANDBOX (VGU PGDCA)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf(
                    "JOIN" to "SELECT s.name, c.title, e.grade FROM students s JOIN enrollments e ON s.id=e.sid JOIN courses c ON e.ccode=c.code;",
                    "GROUP BY" to "SELECT ccode, COUNT(*) AS enrolled FROM enrollments GROUP BY ccode HAVING COUNT(*) >= 1;",
                    "Top Marks" to "SELECT name, city, marks FROM students WHERE marks >= 80 ORDER BY marks DESC;",
                    "BLIS Books" to "SELECT acc_no, title, ddc, copies FROM library_books ORDER BY ddc;",
                    "AVG" to "SELECT AVG(marks) AS avg_marks, MAX(marks) AS max_marks FROM students;"
                ).forEach { (label, q) ->
                    FilterChip(selected = false, onClick = { sql = q; executeQuery() }, label = { Text(label) })
                }
            }
            OutlinedTextField(
                value = sql,
                onValueChange = { sql = it },
                label = { Text("SQL Query") },
                minLines = 3,
                textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                modifier = Modifier.fillMaxWidth().testTag("sqlite_query_input")
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { executeQuery() }, modifier = Modifier.testTag("sqlite_run_btn")) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Run SQL")
                }
                OutlinedButton(onClick = {
                    val activeDb = db ?: return@OutlinedButton
                    runCatching {
                        activeDb.execSQL("DROP TABLE IF EXISTS enrollments"); activeDb.execSQL("DROP TABLE IF EXISTS students")
                        activeDb.execSQL("DROP TABLE IF EXISTS courses"); activeDb.execSQL("DROP TABLE IF EXISTS library_books")
                        val fresh = listOf(
                            "CREATE TABLE students (id INTEGER PRIMARY KEY, name TEXT, city TEXT, marks INTEGER);",
                            "CREATE TABLE courses (code TEXT PRIMARY KEY, title TEXT, credits INTEGER);",
                            "CREATE TABLE enrollments (sid INTEGER, ccode TEXT, grade TEXT);",
                            "CREATE TABLE library_books (acc_no TEXT PRIMARY KEY, title TEXT, author TEXT, ddc TEXT, copies INTEGER);",
                            "INSERT INTO students VALUES (1,'Aarav Sharma','Jaipur',88),(2,'Meera Jain','Kota',92),(3,'Rohan Verma','Udaipur',74),(4,'Pooja Singh','Jodhpur',81),(5,'Karan Rathore','Ajmer',69);",
                            "INSERT INTO courses VALUES ('PG101','C Programming',4),('PG102','DBMS & SQL',4),('PG103','DSA & OS',4),('BL01','Library Society',4);",
                            "INSERT INTO enrollments VALUES (1,'PG101','A'),(1,'PG102','A+'),(2,'PG102','A+'),(2,'BL01','A'),(3,'PG101','B'),(4,'PG103','A'),(5,'PG102','B+');",
                            "INSERT INTO library_books VALUES ('AC-101','Five Laws of Library Science','Ranganathan, S.R.','020',5),('AC-102','Prolegomena to Library Classification','Ranganathan, S.R.','025.4',3),('AC-103','Let Us C','Kanetkar, Yashavant','005.13',7),('AC-104','Database System Concepts','Silberschatz, A.','005.74',4);"
                        )
                        fresh.forEach { activeDb.execSQL(it) }
                    }.onSuccess {
                        onShowMessage("Sandbox tables reset.")
                        executeQuery()
                    }.onFailure {
                        isError = true
                        statusMsg = "Reset failed: ${it.localizedMessage}"
                    }
                }) { Text("Reset DB") }
            }
            Text(statusMsg, style = MaterialTheme.typography.labelSmall, color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
            if (columns.isNotEmpty()) {
                Column(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)) {
                        Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            columns.forEach { col -> Text(col, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace) }
                        }
                    }
                    rows.forEachIndexed { idx, r ->
                        Surface(color = if (idx % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)) {
                            Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                r.forEach { cell -> Text(cell, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BlisCatalogueBuilderCard(onShowMessage: (String) -> Unit) {
    val context = LocalContext.current
    var standard by remember { mutableStateOf("AACR-2R") } // AACR-2R, CCC, MARC-21
    var author by remember { mutableStateOf("Ranganathan, S. R.") }
    var title by remember { mutableStateOf("Prolegomena to Library Classification") }
    var edition by remember { mutableStateOf("3rd ed.") }
    var pubCity by remember { mutableStateOf("Bombay") }
    var publisher by remember { mutableStateOf("Asia Publishing House") }
    var year by remember { mutableStateOf("1967") }
    var pages by remember { mutableStateOf("640 p.") }
    var isbn by remember { mutableStateOf("978-81-85273-42-1") }
    var mainClass by remember { mutableStateOf("2") } // CC main class 2=Library Sci
    var facetP by remember { mutableStateOf("51") }
    var facetE by remember { mutableStateOf("1") }
    var facetS by remember { mutableStateOf("44") }
    var facetT by remember { mutableStateOf("N67") }
    var ddcCall by remember { mutableStateOf("025.43 R21P") }
    var subjectHead by remember { mutableStateOf("CLASSIFICATION — BOOKS") }

    val ccClassNum = remember(mainClass, facetP, facetE, facetS, facetT) {
        buildString {
            append(mainClass.trim())
            if (facetP.isNotBlank()) append(facetP.trim())
            if (facetE.isNotBlank()) append(":${facetE.trim()}")
            if (facetS.isNotBlank()) append(".${facetS.trim()}")
            if (facetT.isNotBlank()) append("'${facetT.trim()}")
        }
    }

    val cardText = remember(standard, author, title, edition, pubCity, publisher, year, pages, isbn, ccClassNum, ddcCall, subjectHead) {
        when (standard) {
            "CCC" -> """
                |CALL NO: $ccClassNum
                |
                |${author.uppercase(Locale.US)}.
                |    $title. $edition. ($year).
                |    $pubCity, $publisher.
                |    $pages
                |
                |TRACING (Reverse):
                |1. $subjectHead
                |2. $title (Title)
            """.trimMargin()
            "MARC-21" -> """
                |020  ## ${'$'}a $isbn
                |082  04 ${'$'}a $ddcCall
                |100  1# ${'$'}a $author
                |245  10 ${'$'}a $title / ${'$'}c $author.
                |250  ## ${'$'}a $edition
                |260  ## ${'$'}a $pubCity : ${'$'}b $publisher, ${'$'}c $year.
                |300  ## ${'$'}a $pages
                |650  #0 ${'$'}a $subjectHead.
            """.trimMargin()
            else -> """
                |$ddcCall
                |
                |$author
                |    $title / $author. -- $edition. -- $pubCity : $publisher, $year.
                |    $pages
                |    ISBN $isbn
                |
                |    1. $subjectHead. I. Title.
            """.trimMargin()
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("VMOU BLIS-03 & BLIS-04 LIVE CARD BUILDER", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("AACR-2R", "CCC", "MARC-21").forEach { s ->
                    FilterChip(selected = standard == s, onClick = { standard = s }, label = { Text(s) })
                }
            }
            Text("CC (PMEST) Assembled Call No: $ccClassNum  |  DDC: $ddcCall", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(value = mainClass, onValueChange = { mainClass = it }, label = { Text("Main") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = facetP, onValueChange = { facetP = it }, label = { Text("[P]") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = facetE, onValueChange = { facetE = it }, label = { Text("[E]") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = facetS, onValueChange = { facetS = it }, label = { Text("[S]") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = facetT, onValueChange = { facetT = it }, label = { Text("[T]") }, singleLine = true, modifier = Modifier.weight(1f))
            }
            OutlinedTextField(value = author, onValueChange = { author = it }, label = { Text("Author (Surname, Forename)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(value = edition, onValueChange = { edition = it }, label = { Text("Edition") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = pages, onValueChange = { pages = it }, label = { Text("Pages") }, singleLine = true, modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(value = pubCity, onValueChange = { pubCity = it }, label = { Text("City") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = publisher, onValueChange = { publisher = it }, label = { Text("Publisher") }, singleLine = true, modifier = Modifier.weight(1.4f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(value = ddcCall, onValueChange = { ddcCall = it }, label = { Text("DDC Call No") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = subjectHead, onValueChange = { subjectHead = it }, label = { Text("Subject Heading") }, singleLine = true, modifier = Modifier.weight(1.4f))
            }
            OutlinedTextField(value = isbn, onValueChange = { isbn = it }, label = { Text("ISBN") }, singleLine = true, modifier = Modifier.fillMaxWidth())

            HorizontalDivider()
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("$standard MAIN ENTRY CARD PREVIEW", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Text(cardText, style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace))
                }
            }
            Button(
                onClick = {
                    DocumentExporter.exportPdfAndShare(
                        context,
                        "BLIS $standard Catalogue Card — $title",
                        "CC: $ccClassNum • DDC: $ddcCall",
                        cardText
                    ).onFailure { onShowMessage("Export failed: ${it.localizedMessage}") }
                },
                modifier = Modifier.fillMaxWidth().testTag("blis_export_card_pdf")
            ) {
                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Export Print-Ready Card PDF")
            }
        }
    }
}

@Composable
fun ProLdcTypingCard(hubStore: CetOfflineHubStore, onShowMessage: (String) -> Unit) {
    val engPassage = "The Rajasthan Staff Selection Board conducts competitive examinations fairly across all districts. Candidates must maintain accuracy, neat formatting, proper punctuation, and steady typing speed during the Phase II efficiency test."
    val hiPassage = "राजस्थान कर्मचारी चयन बोर्ड द्वारा आयोजित परीक्षाओं में सटीक वर्तनी, गति और विराम चिह्नों का विशेष महत्व होता है। नियमित अभ्यास से आप अपनी दक्षता बढ़ा सकते हैं।"

    var isHindi by remember { mutableStateOf(false) }
    var backspaceLock by remember { mutableStateOf(true) }
    val passage = if (isHindi) hiPassage else engPassage

    var typed by remember(isHindi) { mutableStateOf("") }
    var running by remember(isHindi) { mutableStateOf(false) }
    var elapsedSec by remember(isHindi) { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        while (running && elapsedSec < 120) {
            delay(1000L)
            elapsedSec++
        }
    }

    val targetWords = remember(passage) { passage.split(" ") }
    val typedWords = remember(typed) { if (typed.isBlank()) emptyList() else typed.trim().split(Regex("\\s+")) }
    val exactMatches = typedWords.indices.count { i -> i < targetWords.size && typedWords[i] == targetWords[i] }
    val caseErrors = typedWords.indices.count { i -> i < targetWords.size && typedWords[i] != targetWords[i] && typedWords[i].equals(targetWords[i], true) }
    val substitutions = typedWords.indices.count { i -> i < targetWords.size && !typedWords[i].equals(targetWords[i], true) }
    val omissions = (targetWords.size - typedWords.size).coerceAtLeast(0)
    val wpm = if (elapsedSec > 0) ((typedWords.size * 60.0) / elapsedSec).toInt() else 0
    val accuracy = if (typedWords.isNotEmpty()) (exactMatches * 100) / typedWords.size else 100

    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("PRO LDC PHASE-II TYPING SIMULATOR", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(selected = !isHindi, onClick = { isHindi = false }, label = { Text("English") })
                FilterChip(selected = isHindi, onClick = { isHindi = true }, label = { Text("हिंदी Unicode") })
                FilterChip(
                    selected = backspaceLock,
                    onClick = { backspaceLock = !backspaceLock },
                    label = { Text(if (backspaceLock) "Backspace Lock: ON" else "Backspace: Free") }
                )
            }
            Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                Text(passage, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
            }
            OutlinedTextField(
                value = typed,
                onValueChange = { next ->
                    if (!backspaceLock || next.length >= typed.length) {
                        if (!running && next.isNotEmpty()) running = true
                        typed = next
                    }
                },
                placeholder = { Text("Start typing here to auto-start timer…") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth().testTag("pro_typing_input")
            )
            Text("Time: ${elapsedSec}s • Speed: $wpm WPM • Accuracy: $accuracy%", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text("Error Breakdown → Exact: $exactMatches • Case/Cap: $caseErrors • Substitutions: $substitutions • Remaining Words: $omissions", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    running = false
                    hubStore.recordTypingBest(wpm)
                    onShowMessage("Saved typing run: $wpm WPM ($accuracy% acc)")
                }) { Text("Finish & Save") }
                OutlinedButton(onClick = {
                    running = false; typed = ""; elapsedSec = 0
                }) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset")
                }
            }
        }
    }
}
