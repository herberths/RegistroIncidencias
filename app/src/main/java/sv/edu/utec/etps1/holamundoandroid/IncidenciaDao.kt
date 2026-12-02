/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : NUEVO / INTEGRACIÓN SEMANA 18
* Archivo          : IncidenciaDao.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/IncidenciaDao.kt
* Versión          : V0.1
* Fecha            : 2026-12-01
* Propósito Técnico: Data Access Object (@Dao) con operaciones de inserción
*                    y consulta reactiva mediante Flow para Room.
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface IncidenciaDao {
    @Insert
    suspend fun insertar(incidencia: Incidencia)

    @Query("SELECT * FROM Incidencia ORDER BY id DESC")
    fun listar(): Flow<List<Incidencia>>
}