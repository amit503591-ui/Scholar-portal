package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.DocumentExporter
import com.example.data.Cet5000QaBankEngine
import com.example.data.CetBankQa
import com.example.data.CetQaBilingualHelper
import com.example.data.CetQaCategory
import com.example.data.ContentLanguage

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomPaperBuilderDialog(
    onDismiss: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val context = LocalContext.current
    val selectedCats = remember { mutableStateListOf(*CetQaCategory.entries.toTypedArray()) }
    var questionCount by remember { mutableIntStateOf(50) }
    var language by remember { mutableStateOf(ContentLanguage.BOTH) }

    fun generateAndExport() {
        if (selectedCats.isEmpty()) {
            onShowMessage("Select at least one category")
            return
        }
        val pool = mutableListOf<CetBankQa>()
        var idx = 0
        while (pool.size < questionCount) {
            val cat = selectedCats[idx % selectedCats.size]
            val qIdx = (idx / selectedCats.size) % cat.count
            pool.add(Cet5000QaBankEngine.buildItem(cat, qIdx))
            idx++
            if (idx > questionCount * 2) break
        }
        val letters = listOf("A", "B", "C", "D")
        val body = buildString {
            appendLine("SCHOLARDESK — CUSTOM RSMSSB CET PRACTICE PAPER + OMR SHEET")
            appendLine("Questions: ${pool.size}  |  Total Marks: ${pool.size * 2}  |  +2 / -1/3 Negative  |  5th Option (E) Rule")
            appendLine("Rule: Darken circle (E) if not attempting. Leaving >10% completely blank leads to disqualification.")
            appendLine("Categories: ${selectedCats.joinToString(", ") { it.label }}")
            appendLine("================================================================")
            appendLine()
            appendLine("SECTION A — QUESTION PAPER")
            appendLine("----------------------------------------------------------------")
            pool.forEachIndexed { i, qa ->
                val num = i + 1
                val qHi = CetQaBilingualHelper.toHindiText(qa.question)
                append("Q$num. ")
                if (language != ContentLanguage.HINDI) appendLine(qa.question)
                if (language == ContentLanguage.HINDI) appendLine(if (qHi != qa.question) qHi else qa.hindiHint.ifBlank { qa.question })
                if (language == ContentLanguage.BOTH) {
                    val hi = if (qHi != qa.question) qHi else qa.hindiHint
                    if (hi.isNotBlank()) appendLine("    हिंदी: $hi")
                }
                qa.options.forEachIndexed { oIdx, opt ->
                    val oHi = CetQaBilingualHelper.optionToHindi(opt)
                    val text = when (language) {
                        ContentLanguage.ENGLISH -> opt
                        ContentLanguage.HINDI -> oHi
                        ContentLanguage.BOTH -> if (oHi != opt) "$opt / $oHi" else opt
                    }
                    appendLine("    (${letters.getOrElse(oIdx) { "?" }}) $text")
                }
                appendLine("    (E) Not Attempted / प्रश्न अनुत्तरित")
                appendLine()
            }
            appendLine("================================================================")
            appendLine("SECTION B — PRINTABLE A–E OMR BUBBLE SHEET")
            appendLine("Instructions: Fill one circle firmly with blue/black ballpoint pen.")
            appendLine("----------------------------------------------------------------")
            pool.indices.forEach { i ->
                val qNum = (i + 1).toString().padStart(3, '0')
                appendLine("Q$qNum:   (A)   (B)   (C)   (D)   (E)")
            }
            appendLine()
            appendLine("================================================================")
            appendLine("SECTION C — OFFICIAL ANSWER KEY")
            appendLine("----------------------------------------------------------------")
            pool.chunked(5).forEachIndexed { rowIdx, chunk ->
                val line = chunk.mapIndexed { colIdx, qa ->
                    val qNum = (rowIdx * 5 + colIdx + 1).toString().padStart(3, '0')
                    "$qNum:${letters.getOrElse(qa.correctIndex) { "?" }}"
                }.joinToString("    ")
                appendLine(line)
            }
        }
        DocumentExporter.exportPdfAndShare(
            context = context,
            title = "Custom CET Paper (${pool.size} Qs) + OMR Sheet",
            subtitle = "Includes Question Paper, A-E OMR Grid & Answer Key",
            body = body
        ).onSuccess {
            onShowMessage("Exported ${pool.size}Q Paper + A-E OMR + Key PDF")
            onDismiss()
        }.onFailure {
            onShowMessage("PDF export failed: ${it.localizedMessage}")
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Custom Paper + A–E OMR PDF", fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Question Count:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf(25, 50, 100, 150).forEach { cnt ->
                        FilterChip(
                            selected = questionCount == cnt,
                            onClick = { questionCount = cnt },
                            label = { Text("$cnt Qs") },
                            modifier = Modifier.testTag("paper_count_$cnt")
                        )
                    }
                }

                Text("Paper Language:", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    ContentLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = language == lang,
                            onClick = { language = lang },
                            label = { Text(lang.label) }
                        )
                    }
                }

                Text("Include Subjects (${selectedCats.size}/${CetQaCategory.entries.size}):", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    CetQaCategory.entries.forEach { cat ->
                        val picked = cat in selectedCats
                        FilterChip(
                            selected = picked,
                            onClick = {
                                if (picked && selectedCats.size > 1) selectedCats.remove(cat)
                                else if (!picked) selectedCats.add(cat)
                            },
                            label = { Text(cat.label) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { generateAndExport() },
                modifier = Modifier.testTag("paper_export_pdf_btn")
            ) { Text("Export PDF + OMR") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
