/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : NUEVO / INTEGRACIÓN SEMANA 18
* Archivo          : Incidencia.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/Incidencia.kt
* Versión          : V0.1
* Fecha            : 2026-12-01
* Propósito Técnico: Entidad Room (@Entity) que modela la tabla local de
*                    incidencias reportadas en SQLite.
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Incidencia")
data class Incidencia(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val descripcion: String,
    val usuario: String,
    val departamento: String
)