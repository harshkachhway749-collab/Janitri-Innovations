package com.example.janitri_inovation.ui.Repository








import com.example.janitri_inovation.ui.DAO.VitalDao

import com.example.janitri_inovation.ui.VitalEntity
import kotlinx.coroutines.flow.Flow

class VitalsRepository(
    private val dao: VitalDao
) {

    // Get all vitals from Room
    fun getVitals(): Flow<List<VitalEntity>> {
        return dao.getAllVitals()
    }

    // Insert new vital
    suspend fun insertVital(vital: VitalEntity) {
        dao.insertVital(vital)
    }

    // Delete a vital
    suspend fun deleteVital(vital: VitalEntity) {
        dao.deleteVital(vital)
    }

    // Update an existing vital
    suspend fun updateVital(vital: VitalEntity) {
        dao.updateVital(vital)
    }
}
