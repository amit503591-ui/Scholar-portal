package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter

private data class TraceDeck(val title: String, val code: String, val steps: List<String>)

private val pgdcaTraces = listOf(
    TraceDeck(
        "C Pointer Swap",
        "int x=5, y=9;\nvoid swap(int *a, int *b){\n  int t=*a; *a=*b; *b=t;\n}\nswap(&x, &y);",
        listOf(
            "Step 1: Stack allocates x=5 (addr 0x100), y=9 (addr 0x104).",
            "Step 2: swap receives a=0x100, b=0x104 (addresses, NOT copies!).",
            "Step 3: t = *a → reads value at 0x100 → t=5.",
            "Step 4: *a = *b → writes 9 into 0x100 → x becomes 9.",
            "Step 5: *b = t → writes 5 into 0x104 → y becomes 5.",
            "Result: x=9, y=5 (Call by Reference succeeded!)."
        )
    ),
    TraceDeck(
        "Bubble Sort Pass",
        "arr = [29, 10, 14, 37, 13]",
        listOf(
            "Start: [29, 10, 14, 37, 13]",
            "Pass 1: [10, 14, 29, 13, | 37]  (37 bubbled to end!)",
            "Pass 2: [10, 14, 13, | 29, 37]",
            "Pass 3: [10, 13, | 14, 29, 37]",
            "Pass 4: [10, 13, 14, 29, 37]  (Sorted! Time: O(n²))"
        )
    ),
    TraceDeck(
        "BST Traversals",
        "      50\n     /  \\\n   30    70\n  /  \\     \\\n 20  40    80",
        listOf(
            "Inorder (L-Root-R):   20 → 30 → 40 → 50 → 70 → 80  (ALWAYS sorted!)",
            "Preorder (Root-L-R):  50 → 30 → 20 → 40 → 70 → 80  (Used to clone tree)",
            "Postorder (L-R-Root): 20 → 40 → 30 → 80 → 70 → 50  (Used to delete tree)"
        )
    ),
    TraceDeck(
        "SQL INNER JOIN + GROUP BY",
        "Students(id, name, dept_id)\nDepts(id, dept_name)\nSELECT d.dept_name, COUNT(*)\nFROM Students s INNER JOIN Depts d\n  ON s.dept_id = d.id\nGROUP BY d.dept_name;",
        listOf(
            "Step 1 (FROM): Pair Students & Depts rows.",
            "Step 2 (ON s.dept_id = d.id): Keep ONLY matching rows (INNER JOIN).",
            "Step 3 (GROUP BY d.dept_name): Bucket rows by dept (e.g., CS, IT).",
            "Step 4 (SELECT COUNT(*)): Output → CS | 3,  IT | 2.",
            "Tip: Use LEFT JOIN to keep students whose dept_id is NULL."
        )
    )
)

private val pgdcaVivaCards = listOf(
    "HTTP vs HTTPS Port?" to "HTTP = Port 80 (plaintext). HTTPS = Port 443 (TLS/SSL encrypted).",
    "1NF vs 2NF vs 3NF vs BCNF?" to "1NF: Atomic values. 2NF: No partial dep. 3NF: No transitive dep. BCNF: Every determinant is a candidate key.",
    "struct vs union in C?" to "struct allocates separate memory for each member; union shares memory equal to its largest member.",
    "Stack vs Queue?" to "Stack = LIFO (recursion, undo). Queue = FIFO (CPU scheduling, BFS graph).",
    "Overloading vs Overriding?" to "Overloading = compile-time (same name, diff params). Overriding = runtime (subclass redefines superclass method).",
    "DDL vs DML vs DCL vs TCL?" to "DDL: CREATE/ALTER/DROP/TRUNCATE • DML: SELECT/INSERT/UPDATE/DELETE • DCL: GRANT/REVOKE • TCL: COMMIT/ROLLBACK.",
    "Binary Search Time Complexity?" to "O(log n) — requires a SORTED array. Linear search is O(n).",
    "OSI Layer of Router vs Switch?" to "Switch = Layer 2 (Data Link, MAC). Router = Layer 3 (Network, IP)."
)

@Composable
fun PgdcaCodeTracerView() {
    var deckIdx by remember { mutableIntStateOf(0) }
    var stepIdx by remember(deckIdx) { mutableIntStateOf(0) }
    val deck = pgdcaTraces[deckIdx]

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pgdcaTraces.forEachIndexed { idx, d ->
                FilterChip(selected = deckIdx == idx, onClick = { deckIdx = idx }, label = { Text(d.title) })
            }
        }
        Surface(color = MaterialTheme.colorScheme.surfaceContainerHighest, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
            Text(deck.code, style = MaterialTheme.typography.bodySmall, fontFamily = FontFamily.Monospace, modifier = Modifier.padding(14.dp))
        }
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("TRACE STEP ${stepIdx + 1} / ${deck.steps.size}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(deck.steps[stepIdx], style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = { if (stepIdx > 0) stepIdx-- }, enabled = stepIdx > 0) {
                Icon(Icons.Rounded.ArrowBack, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Prev")
            }
            Button(onClick = { stepIdx = (stepIdx + 1) % deck.steps.size }) {
                Text(if (stepIdx + 1 < deck.steps.size) "Next Step" else "Restart")
                Spacer(modifier = Modifier.width(4.dp))
                Icon(Icons.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
fun PgdcaVivaFlashcardsView() {
    var idx by remember { mutableIntStateOf(0) }
    var flipped by remember(idx) { mutableStateOf(false) }
    val (q, a) = pgdcaVivaCards[idx]

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
            color = if (flipped) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("VIVA CARD ${idx + 1} / ${pgdcaVivaCards.size} • ${if (flipped) "ANSWER" else "QUESTION"}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                Text(if (flipped) a else q, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { flipped = !flipped }, modifier = Modifier.weight(1f)) {
                Text(if (flipped) "Show Question" else "Reveal Answer")
            }
            Button(onClick = { idx = (idx + 1) % pgdcaVivaCards.size }, modifier = Modifier.weight(1f)) {
                Text("Next Card")
            }
        }
    }
}

@Composable
fun PgdcaSynopsisBuilderView(onShowMessage: (String) -> Unit) {
    val context = LocalContext.current
    val topics = listOf(
        "Student Attendance & Fee Portal",
        "Library Management System (SQL + Web)",
        "Clinic Appointment Scheduler",
        "Inventory & GST Billing App",
        "Online Quiz & Result Dashboard"
    )
    var selectedTopic by remember { mutableStateOf(topics.first()) }
    var studentName by remember { mutableStateOf("") }
    var guideName by remember { mutableStateOf("") }
    var techStack by remember { mutableStateOf("HTML5, CSS3, JavaScript, SQL / PHP or Java") }

    fun buildSynopsis(): String = buildString {
        appendLine("VIVEKANANDA GLOBAL UNIVERSITY (VGU), JAIPUR — ONLINE / CDOE")
        appendLine("PGDCA MINOR / MAJOR PROJECT SYNOPSIS")
        appendLine("================================================================")
        appendLine("Project Title: $selectedTopic")
        appendLine("Candidate Name: ${studentName.ifBlank { "[Your Full Name]" }}")
        appendLine("Project Guide: ${guideName.ifBlank { "[Guide Name]" }}")
        appendLine("Technology Stack: $techStack")
        appendLine()
        appendLine("1. ABSTRACT & PROBLEM STATEMENT")
        appendLine("Manual record management causes delays, duplication, and reporting errors. This project delivers a clean, normalized digital portal for $selectedTopic.")
        appendLine()
        appendLine("2. OBJECTIVES")
        appendLine("• Automate daily data entry, search, and report generation.")
        appendLine("• Maintain 3NF normalized relational database tables with PK/FK integrity.")
        appendLine("• Provide role-based access (Admin & User) with clean validation.")
        appendLine()
        appendLine("3. SOFTWARE & HARDWARE REQUIREMENTS (SRS)")
        appendLine("• Hardware: 4GB+ RAM, Dual-Core CPU, 10GB free storage.")
        appendLine("• Software: Modern Web Browser, VS Code, MySQL/SQLite, Local Server.")
        appendLine()
        appendLine("4. SYSTEM DESIGN CHECKLIST")
        appendLine("• Context Diagram (DFD Level 0) & Functional DFD Level 1")
        appendLine("• Entity-Relationship (ER) Diagram showing 1:1, 1:N & M:N relations")
        appendLine("• Normalized Tables (Users, Core Records, Logs/Transactions)")
        appendLine()
        appendLine("5. TESTING PLAN (SAMPLE TEST CASES)")
        appendLine("• TC-01: Invalid login blocked with error message.")
        appendLine("• TC-02: Valid record insert reflected immediately in report view.")
        appendLine("• TC-03: Duplicate primary key rejected by database constraint.")
        appendLine("• TC-04: Search & filter returns accurate matching records.")
        appendLine()
        appendLine("6. CONCLUSION & FUTURE SCOPE")
        appendLine("The system streamlines workflows and can expand with mobile sync, automated email/SMS reminders, and exportable analytics.")
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Pick Project Topic:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            topics.forEach { t ->
                FilterChip(selected = selectedTopic == t, onClick = { selectedTopic = t }, label = { Text(t.substringBefore(" (")) })
            }
        }
        OutlinedTextField(value = studentName, onValueChange = { studentName = it }, label = { Text("Student Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = guideName, onValueChange = { guideName = it }, label = { Text("Guide Name (Optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = techStack, onValueChange = { techStack = it }, label = { Text("Tech Stack") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(4.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    DocumentExporter.exportPdfAndShare(context, "VGU PGDCA Synopsis — $selectedTopic", "Project Proposal", buildSynopsis())
                        .onFailure { onShowMessage("PDF export failed: ${it.localizedMessage}") }
                },
                modifier = Modifier.weight(1f).testTag("pgdca_synopsis_pdf_btn")
            ) {
                Icon(Icons.Rounded.PictureAsPdf, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Export PDF")
            }
            OutlinedButton(
                onClick = {
                    DocumentExporter.exportDocxAndShare(context, "VGU PGDCA Synopsis — $selectedTopic", "Project Proposal", buildSynopsis())
                        .onFailure { onShowMessage("DOCX export failed: ${it.localizedMessage}") }
                },
                modifier = Modifier.weight(1f).testTag("pgdca_synopsis_docx_btn")
            ) {
                Icon(Icons.Rounded.Description, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Export DOCX")
            }
        }
    }
}
