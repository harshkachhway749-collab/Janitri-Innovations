package com.example.janitri_inovation.ui



import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.janitri_inovation.ui.Data.VitalUiModel
import com.example.janitri_inovation.ui.LocalDatabase.VitalsDatabase
import com.example.janitri_inovation.ui.Repository.VitalsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class VitalsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: VitalsRepository

    val vitals: StateFlow<List<VitalUiModel>>

    init {
        val dao = VitalsDatabase
            .getDatabase(application)
            .vitalDao()

        repository = VitalsRepository(dao)

        vitals = repository.getVitals()
            .map { list ->
                list.map { entity ->
                    VitalUiModel(
                        id = entity.id,
                        heartRate = entity.heartRate,
                        sysBp = entity.sysBp,
                        diaBp = entity.diaBp,
                        weight = entity.weight,
                        babyKicks = entity.babyKicks,
                        timestamp = entity.timestamp,
                        dateTime = formatDate(entity.timestamp)
                    )
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    }

    /* ---------- ADD ---------- */
    fun addVital(vital: VitalUiModel) {
        viewModelScope.launch {
            repository.insertVital(
                VitalEntity(
                    heartRate = vital.heartRate,
                    sysBp = vital.sysBp,
                    diaBp = vital.diaBp,
                    weight = vital.weight,
                    babyKicks = vital.babyKicks,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    /* ---------- DELETE ---------- */
    fun deleteVital(vital: VitalUiModel) {
        viewModelScope.launch {
            repository.deleteVital(
                VitalEntity(
                    id = vital.id,
                    heartRate = vital.heartRate,
                    sysBp = vital.sysBp,
                    diaBp = vital.diaBp,
                    weight = vital.weight,
                    babyKicks = vital.babyKicks,
                    timestamp = vital.timestamp
                )
            )
        }
    }

    /* ---------- UPDATE ---------- */
    fun updateVital(vital: VitalUiModel) {
        viewModelScope.launch {
            repository.updateVital(
                VitalEntity(
                    id = vital.id,
                    heartRate = vital.heartRate,
                    sysBp = vital.sysBp,
                    diaBp = vital.diaBp,
                    weight = vital.weight,
                    babyKicks = vital.babyKicks,
                    timestamp = vital.timestamp
                )
            )
        }
    }

    private fun formatDate(timestamp: Long): String {
        val formatter = java.text.SimpleDateFormat(
            "dd MMM yyyy, hh:mm a",
            java.util.Locale.getDefault()
        )
        return formatter.format(java.util.Date(timestamp))
    }
}

