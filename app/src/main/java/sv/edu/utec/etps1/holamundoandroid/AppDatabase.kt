/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : NUEVO / INTEGRACIÓN SEMANA 18
* Archivo          : AppDatabase.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/AppDatabase.kt
* Versión          : V0.1
* Fecha            : 2026-12-01
* Propósito Técnico: Configuración Singleton de RoomDatabase para persistencia
*                    local en SQLite (incidencias_db).
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Incidencia::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun incidenciaDao(): IncidenciaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "incidencias_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}