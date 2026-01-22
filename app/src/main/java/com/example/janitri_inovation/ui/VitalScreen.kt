package com.example.janitri_inovation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.janitri_inovation.ui.Data.VitalUiModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/* ---------------- DATE FORMATTER ---------------- */
fun formatDate(timestamp: Long): String {
    val sdf = SimpleDateFormat(
        "dd MMM yyyy, hh:mm a",
        Locale.getDefault()
    )
    return sdf.format(Date(timestamp))
}

/* ---------------- MAIN SCREEN ---------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VitalsScreen(
    modifier: Modifier = Modifier,
    vitalsList: List<VitalUiModel>,
    onAddVital: (VitalUiModel) -> Unit,
    onDeleteVital: (VitalUiModel) -> Unit,
    onUpdateVital: (VitalUiModel) -> Unit
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var vitalToEdit by remember { mutableStateOf<VitalUiModel?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = { Text("Track My Pregnancy") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Vital")
            }
        }
    ) { padding ->

        // Empty state
        if (vitalsList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No vitals added yet")
            }
        } else {
            // List of vitals
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(vitalsList, key = { it.id }) { vital ->
                    VitalCard(
                        vital = vital,
                        onDelete = { onDeleteVital(vital) },
                        onEdit = {
                            vitalToEdit = vital
                            showEditDialog = true
                        }
                    )
                }
            }
        }

        // Add vital dialog
        if (showAddDialog) {
            VitalDialog(
                title = "Add Vitals",
                initialVital = null,
                onDismiss = { showAddDialog = false },
                onSave = {
                    onAddVital(it)
                    showAddDialog = false
                }
            )
        }

        // Edit vital dialog
        if (showEditDialog && vitalToEdit != null) {
            VitalDialog(
                title = "Edit Vitals",
                initialVital = vitalToEdit,
                onDismiss = {
                    showEditDialog = false
                    vitalToEdit = null
                },
                onSave = {
                    onUpdateVital(it)
                    showEditDialog = false
                    vitalToEdit = null
                }
            )
        }
    }
}

/* ---------------- CARD UI ---------------- */
@Composable
fun VitalCard(
    vital: VitalUiModel,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE1BEE7))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("❤️ ${vital.heartRate} bpm")
                Text("🩺 ${vital.sysBp}/${vital.diaBp} mmHg")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("⚖️ ${vital.weight} kg")
                Text("👶 ${vital.babyKicks ?: "-"} kicks")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = formatDate(vital.timestamp),
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Action buttons row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TextButton(onClick = onEdit) {
                    Text("Edit", color = Color.Blue)
                }
                TextButton(onClick = onDelete) {
                    Text("Delete", color = Color.Red)
                }
            }
        }
    }
}

/* ---------------- ADD / EDIT DIALOG ---------------- */
@Composable
fun VitalDialog(
    title: String,
    initialVital: VitalUiModel?,
    onDismiss: () -> Unit,
    onSave: (VitalUiModel) -> Unit
) {
    var heartRate by remember { mutableStateOf(initialVital?.heartRate?.toString() ?: "") }
    var sysBp by remember { mutableStateOf(initialVital?.sysBp?.toString() ?: "") }
    var diaBp by remember { mutableStateOf(initialVital?.diaBp?.toString() ?: "") }
    var weight by remember { mutableStateOf(initialVital?.weight?.toString() ?: "") }
    var babyKicks by remember { mutableStateOf(initialVital?.babyKicks?.toString() ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        confirmButton = {
            TextButton(
                onClick = {
                    val hr = heartRate.toIntOrNull()
                    val sbp = sysBp.toIntOrNull()
                    val dbp = diaBp.toIntOrNull()
                    val wt = weight.toIntOrNull()
                    val kicks = babyKicks.toIntOrNull()

                    if (hr != null && sbp != null && dbp != null && wt != null) {
                        onSave(
                            VitalUiModel(
                                id = initialVital?.id ?: 0,
                                heartRate = hr,
                                sysBp = sbp,
                                diaBp = dbp,
                                weight = wt,
                                babyKicks = kicks,
                                timestamp = initialVital?.timestamp ?: System.currentTimeMillis(),
                                dateTime = formatDate(initialVital?.timestamp ?: System.currentTimeMillis())
                            )
                        )
                    }
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(heartRate, { heartRate = it }, label = { Text("Heart Rate") })
                OutlinedTextField(sysBp, { sysBp = it }, label = { Text("Systolic BP") })
                OutlinedTextField(diaBp, { diaBp = it }, label = { Text("Diastolic BP") })
                OutlinedTextField(weight, { weight = it }, label = { Text("Weight (kg)") })
                OutlinedTextField(babyKicks, { babyKicks = it }, label = { Text("Baby Kicks (optional)") })
            }
        }
    )
}
