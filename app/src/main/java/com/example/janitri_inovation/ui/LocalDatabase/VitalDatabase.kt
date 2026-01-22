package com.example.janitri_inovation.ui.LocalDatabase



import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.janitri_inovation.ui.DAO.VitalDao
import com.example.janitri_inovation.ui.VitalEntity

@Database(
    entities = [VitalEntity::class],
    version = 1,
    exportSchema = false
)
abstract class VitalsDatabase : RoomDatabase() {

    abstract fun vitalDao(): VitalDao

    companion object {
        @Volatile
        private var INSTANCE: VitalsDatabase? = null

        fun getDatabase(context: Context): VitalsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VitalsDatabase::class.java,
                    "vitals_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
