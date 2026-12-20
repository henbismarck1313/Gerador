package com.configbatch.android.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.configbatch.android.BatchOptions
import com.configbatch.android.ConfigEntry
import com.configbatch.android.GeneratedConfig
import com.configbatch.android.GenerationMode
import com.configbatch.android.MainUiState

private val BgDark = Color(0xFF0B0D17)
private val SurfaceDark = Color(0xFF131726)
private val BorderDark = Color(0xFF242B42)
private val AccentEmerald = Color(0xFF10B981)
private val AccentEmeraldDark = Color(0xFF059669)
private val TextPrimary = Color(0xFFF8FAFC)
private val TextMuted = Color(0xFF94A3B8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfigBatchApp(
    state: MainUiState,
    onTabSelected: (Int) -> Unit,
    onImportTemplateClick: () -> Unit,
    onResetSampleClick: () -> Unit,
    onPickOutputFolderClick: () -> Unit,
    onEntryChanged: (String, String) -> Unit,
    onOptionsChanged: ((BatchOptions) -> BatchOptions) -> Unit,
    onGeneratePreviewClick: () -> Unit,
    onExportSafClick: () -> Unit,
    onInspectChanged: (String, String) -> Unit
) {
    val isSettingsOpen = state.activeTab == 1

    Scaffold(
        containerColor = BgDark,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isSettingsOpen) "Ajustes" else "Gerador",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = TextPrimary
                    )
                },
                actions = {
                    if (isSettingsOpen) {
                        TextButton(onClick = { onTabSelected(0) }) {
                            Text("Voltar", color = AccentEmerald, fontWeight = FontWeight.SemiBold)
                        }
                    } else {
                        IconButton(onClick = { onTabSelected(1) }) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "Ajustes",
                                tint = TextMuted
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BgDark,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(BgDark)
        ) {
            if (state.isBusy) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(),
                    color = AccentEmerald,
                    trackColor = SurfaceDark
                )
            }

            if (isSettingsOpen) {
                SettingsScreen(
                    state = state,
                    onImportTemplateClick = onImportTemplateClick,
                    onResetSampleClick = onResetSampleClick,
                    onPickOutputFolderClick = onPickOutputFolderClick,
                    onEntryChanged = onEntryChanged,
                    onOptionsChanged = onOptionsChanged,
                    onExportSafClick = onExportSafClick,
                    onInspectChanged = onInspectChanged
                )
            } else {
                MainGeneratorScreen(
                    state = state,
                    onGenerateClick = onGeneratePreviewClick,
                    onPickFolderClick = onPickOutputFolderClick
                )
            }
        }
    }
}

@Composable
private fun MainGeneratorScreen(
    state: MainUiState,
    onGenerateClick: () -> Unit,
    onPickFolderClick: () -> Unit
) {
    val context = LocalContext.current
    var selectedItem by remember { mutableStateOf<GeneratedConfig?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        // Botão principal moderno
        Button(
            onClick = onGenerateClick,
            enabled = !state.isBusy,
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(vertical = 18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color(0xFF042F2E)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(listOf(AccentEmerald, AccentEmeraldDark)),
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = Color(0xFF042F2E)
            )
            Spacer(modifier = Modifier.size(10.dp))
            Text(
                text = if (state.isBusy) "Gerando..." else "Gerar .Config",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF042F2E)
            )
        }

        if (state.selectedFolderUri == null) {
            OutlinedButton(
                onClick = onPickFolderClick,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.FolderOpen,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = TextMuted
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text("Escolher pasta para salvar automaticamente", color = TextMuted)
            }
        }

        if (state.statusMessage.isNotBlank()) {
            Text(
                text = state.statusMessage,
                style = MaterialTheme.typography.bodySmall,
                color = AccentEmerald,
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        // Lista limpa apenas com os códigos gerados
        if (state.previewBatch.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Toque em Gerar .Config para criar os arquivos",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMuted
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.previewBatch, key = { it.filename }) { item ->
                    GeneratedItemRow(
                        item = item,
                        onOpen = { selectedItem = item },
                        onCopy = { copyToClipboard(context, item.filename, item.content) }
                    )
                }
            }
        }
    }

    selectedItem?.let { item ->
        AlertDialog(
            onDismissRequest = { selectedItem = null },
            containerColor = SurfaceDark,
            titleContentColor = TextPrimary,
            textContentColor = TextMuted,
            title = {
                Text(item.filename, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.SemiBold)
            },
            text = {
                Text(
                    text = item.content.trimEnd('\n'),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = TextPrimary,
                    lineHeight = 16.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        copyToClipboard(context, item.filename, item.content)
                        selectedItem = null
                    }
                ) {
                    Text("Copiar", color = AccentEmerald)
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedItem = null }) {
                    Text("Fechar", color = TextMuted)
                }
            }
        )
    }
}

@Composable
private fun GeneratedItemRow(
    item: GeneratedConfig,
    onOpen: () -> Unit,
    onCopy: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        border = BorderStroke(1.dp, BorderDark)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = AccentEmerald,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = item.filename,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
            IconButton(
                onClick = onCopy,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = "Copiar",
                    tint = TextMuted,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun SettingsScreen(
    state: MainUiState,
    onImportTemplateClick: () -> Unit,
    onResetSampleClick: () -> Unit,
    onPickOutputFolderClick: () -> Unit,
    onEntryChanged: (String, String) -> Unit,
    onOptionsChanged: ((BatchOptions) -> BatchOptions) -> Unit,
    onExportSafClick: () -> Unit,
    onInspectChanged: (String, String) -> Unit
) {
    val opts = state.batchOptions
    val scrollState = rememberScrollState()
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        focusedBorderColor = AccentEmerald,
        unfocusedBorderColor = BorderDark,
        focusedLabelColor = AccentEmerald,
        unfocusedLabelColor = TextMuted
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DarkSectionCard(title = "Pasta de saída (SAF)") {
            Text(
                text = state.selectedFolderUri?.lastPathSegment ?: "Nenhuma pasta selecionada",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
            OutlinedButton(
                onClick = onPickOutputFolderClick,
                border = BorderStroke(1.dp, BorderDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Escolher pasta (SAF)", color = TextPrimary)
            }
            if (state.previewBatch.isNotEmpty()) {
                Button(
                    onClick = onExportSafClick,
                    colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald, contentColor = Color(0xFF042F2E)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Salvar lote atual + CSV", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        DarkSectionCard(title = "Sequência e quantidade") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = opts.count.toString(),
                    onValueChange = { value ->
                        val parsed = value.filter(Char::isDigit).toIntOrNull() ?: 20
                        onOptionsChanged { it.copy(count = parsed.coerceIn(1, 200)) }
                    },
                    label = { Text("Quantidade") },
                    singleLine = true,
                    colors = fieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = opts.startIndex.toString(),
                    onValueChange = { value ->
                        val parsed = value.filter(Char::isDigit).toIntOrNull() ?: 1
                        onOptionsChanged { it.copy(startIndex = parsed.coerceAtLeast(1)) }
                    },
                    label = { Text("Próximo nº") },
                    singleLine = true,
                    colors = fieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
            OutlinedTextField(
                value = opts.prefix,
                onValueChange = { value -> onOptionsChanged { it.copy(prefix = value) } },
                label = { Text("Prefixo (vazio = 001.config)") },
                singleLine = true,
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth()
            )
            TextButton(onClick = { onOptionsChanged { it.copy(startIndex = 1) } }) {
                Text("Reiniciar sequência em 001", color = AccentEmerald)
            }
        }

        DarkSectionCard(title = "Modelo base (.config)") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onImportTemplateClick,
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Importar .config", color = TextPrimary)
                }
                TextButton(onClick = onResetSampleClick) {
                    Text("Restaurar", color = TextMuted)
                }
            }
            state.entries.forEach { entry ->
                DarkEntryRow(entry = entry, fieldColors = fieldColors, onValueChange = { onEntryChanged(entry.key, it) })
            }
            HorizontalDivider(color = BorderDark)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GenerationMode.entries.forEach { mode ->
                    val selected = opts.mode == mode
                    if (selected) {
                        Button(
                            onClick = { onOptionsChanged { it.copy(mode = mode) } },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentEmerald, contentColor = Color(0xFF042F2E)),
                            modifier = Modifier.weight(1f)
                        ) { Text(mode.label, maxLines = 1, fontSize = 11.sp) }
                    } else {
                        OutlinedButton(
                            onClick = { onOptionsChanged { it.copy(mode = mode) } },
                            border = BorderStroke(1.dp, BorderDark),
                            modifier = Modifier.weight(1f)
                        ) { Text(mode.label, maxLines = 1, fontSize = 11.sp, color = TextMuted) }
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Data/hora manual", color = TextPrimary, style = MaterialTheme.typography.bodySmall)
                Switch(
                    checked = opts.useManualTimestamp,
                    onCheckedChange = { checked -> onOptionsChanged { it.copy(useManualTimestamp = checked) } }
                )
            }
            if (opts.useManualTimestamp) {
                OutlinedTextField(
                    value = opts.manualTimestamp,
                    onValueChange = { value -> onOptionsChanged { it.copy(manualTimestamp = value) } },
                    label = { Text("Timestamp") },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace)
                )
            }
        }

        DarkSectionCard(title = "Inspetor Hex local") {
            OutlinedTextField(
                value = state.inspectionInput,
                onValueChange = { onInspectChanged(it, state.inspectionMode) },
                label = { Text("Entrada (${state.inspectionMode})") },
                colors = fieldColors,
                minLines = 2,
                modifier = Modifier.fillMaxWidth(),
                textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace)
            )
            if (state.inspectionResult.error != null) {
                Text(state.inspectionResult.error, color = Color(0xFFEF4444), fontSize = 12.sp)
            } else {
                Text(
                    text = "ASCII: ${state.inspectionResult.ascii.ifEmpty { "—" }}",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = TextMuted
                )
                Text(
                    text = "Base64: ${state.inspectionResult.base64.ifEmpty { "—" }}",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }
        }
    }
}

@Composable
private fun DarkEntryRow(
    entry: ConfigEntry,
    fieldColors: androidx.compose.material3.TextFieldColors,
    onValueChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = "${entry.key}  (${entry.value.length}/${entry.expectedLength})",
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            color = if (entry.validationError == null) AccentEmerald else Color(0xFFEF4444)
        )
        OutlinedTextField(
            value = entry.value,
            onValueChange = onValueChange,
            singleLine = true,
            colors = fieldColors,
            modifier = Modifier.fillMaxWidth(),
            textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace)
        )
    }
}

@Composable
private fun DarkSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        border = BorderStroke(1.dp, BorderDark)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            content()
        }
    }
}

private fun copyToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
}
