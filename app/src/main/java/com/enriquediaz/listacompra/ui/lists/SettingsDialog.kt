package com.enriquediaz.listacompra.ui.lists

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.enriquediaz.listacompra.data.repository.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsDialog(
    currentPrefs: UserPreferences,
    onDismiss: () -> Unit,
    onSave: (String, Boolean, Boolean, String) -> Unit
) {
    // Inicializamos los estados con las preferencias actuales
    var supermarket by remember { mutableStateOf(currentPrefs.supermarket) }
    var showImages by remember { mutableStateOf(currentPrefs.showImages) }
    var showPrices by remember { mutableStateOf(currentPrefs.showPrices) }
    var themeMode by remember { mutableStateOf(currentPrefs.themeMode) }
    var expanded by remember { mutableStateOf(false) }

    val supermarkets = listOf("Mercadona", "Carrefour", "Consum", "Dia", "Alcampo", "Otro / Ninguno")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Ajustes de la App", fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text("Estilo visual y experiencia de compra:")
                Spacer(modifier = Modifier.height(12.dp))

                // Selector de Modo de Diseño (Cozy vs Normal)
                Text("Tema de la app:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = themeMode == "cozy",
                        onClick = { themeMode = "cozy" },
                        label = { Text("🌸 Modo Cozy") },
                        modifier = Modifier.weight(1f)
                    )
                    FilterChip(
                        selected = themeMode == "normal",
                        onClick = { themeMode = "normal" },
                        label = { Text("⚡ Modo Normal") },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Selector de Súper
                Text("Supermercado preferido:", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(6.dp))
                Box {
                    OutlinedButton(
                        onClick = { expanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (supermarket.isEmpty()) "Ninguno seleccionado" else supermarket)
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        supermarkets.forEach { store ->
                            DropdownMenuItem(
                                text = { Text(store) },
                                onClick = {
                                    supermarket = if (store == "Otro / Ninguno") "" else store
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Toggles
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = showImages, onCheckedChange = { showImages = it })
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Mostrar imágenes de productos")
                }
                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = showPrices, onCheckedChange = { showPrices = it })
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Mostrar precios estimados")
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(supermarket, showImages, showPrices, themeMode)
                onDismiss()
            }) {
                Text("Guardar cambios")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
