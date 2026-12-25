const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

test("Unauthenticated users cannot read or write any ScholarDesk collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").doc("upsc_cse").set({
      userId: ALICE_UID,
      jobId: "upsc_cse",
      title: "Civil Services",
      category: "Civil Services",
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Owner can create, update, and read profile, rejecting cross-user and extra keys", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      selectedQualifications: ["B.Tech / B.E. (Engineering)"],
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Alice Sharma",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user read & write denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field / role escalation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Future",
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Owner can bookmark and list govt jobs; cross-user access denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 4000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").doc("ssc_cgl").set({
      userId: ALICE_UID,
      jobId: "ssc_cgl",
      title: "SSC CGL",
      category: "SSC",
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").get()
  );

  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("bookmarkedJobs").doc("ssc_cgl").delete()
  );
});

test("Owner can save career plans and paper analyses; invalid payloads rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 4000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("careerPlans").doc("plan_1").set({
      userId: ALICE_UID,
      focusGoal: "Government Jobs",
      qualifications: ["B.Tech / B.E. (Engineering)", "Diploma / Polytechnic"],
      profileSummary: "Strong technical match for SSC JE, GATE PSU, and Engineering Services.",
      topPaths: ["SSC JE", "GATE PSU"],
      nextSteps: ["Review past 5 year papers"],
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("paperAnalyses").doc("analysis_1").set({
      userId: ALICE_UID,
      title: "SSC CGL Quant Comparison",
      sourceNames: ["2023.pdf", "2024.pdf"],
      overview: "Trigonometry and Algebra repeat heavily across both years.",
      topTopics: ["Trigonometry", "Geometry"],
      topQuestions: ["Find sin^2(x) + cos^2(x)"],
      createdAt: past,
      updatedAt: past,
    })
  );

  // Reject extra `id` field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("careerPlans").doc("plan_bad").set({
      id: "plan_bad",
      userId: ALICE_UID,
      focusGoal: "Government Jobs",
      qualifications: ["10th Pass"],
      profileSummary: "Summary",
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Study groups enforce membership, safe join-by-code, and shared deck privacy", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 4000);
  const now = new Date(Date.now() - 1000);

  // Alice creates a study group
  await assertSucceeds(
    aliceDb.collection("studyGroups").doc("UPSC27AB").set({
      name: "UPSC Prelims Squad",
      joinCode: "UPSC27AB",
      ownerId: ALICE_UID,
      memberIds: [ALICE_UID],
      createdAt: past,
      updatedAt: past,
    })
  );

  // Unauthenticated cannot read or write
  await assertFails(unauthDb.collection("studyGroups").doc("UPSC27AB").get());

  // Non-member Bob cannot create a shared deck before joining
  await assertFails(
    bobDb.collection("studyGroups").doc("UPSC27AB").collection("sharedDecks").doc("deck_1").set({
      authorId: BOB_UID,
      authorName: "Bob",
      title: "Sneak Deck",
      subject: "Polity",
      cards: [{ front: "Q", back: "A", hint: "" }],
      createdAt: now,
      updatedAt: now,
    })
  );

  // Bob cannot hijack ownerId or overwrite Alice out of memberIds
  await assertFails(
    bobDb.collection("studyGroups").doc("UPSC27AB").update({
      memberIds: [BOB_UID],
      updatedAt: now,
    })
  );

  // Bob legitimately joins by appending himself
  await assertSucceeds(
    bobDb.collection("studyGroups").doc("UPSC27AB").update({
      memberIds: [ALICE_UID, BOB_UID],
      updatedAt: now,
    })
  );

  // Now Bob can share and read decks in the group
  await assertSucceeds(
    bobDb.collection("studyGroups").doc("UPSC27AB").collection("sharedDecks").doc("deck_1").set({
      authorId: BOB_UID,
      authorName: "Bob",
      title: "Indian Polity Articles",
      subject: "Polity",
      cards: [{ front: "Article 14", back: "Equality before law", hint: "Fundamental Right" }],
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("studyGroups").doc("UPSC27AB").collection("sharedDecks").get()
  );
});
