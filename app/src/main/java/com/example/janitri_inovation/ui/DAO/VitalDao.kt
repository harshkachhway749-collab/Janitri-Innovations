package com.example.janitri_inovation.ui.DAO



import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.janitri_inovation.ui.VitalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VitalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVital(vital: VitalEntity)

    @Query("SELECT * FROM vitals ORDER BY timestamp DESC")
    fun getAllVitals(): Flow<List<VitalEntity>>

    @Delete
    suspend fun deleteVital(vital: VitalEntity)

    @Update
    suspend fun updateVital(vital: VitalEntity)
}
