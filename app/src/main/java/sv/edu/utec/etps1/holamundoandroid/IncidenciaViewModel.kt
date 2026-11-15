/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : NUEVO / INTEGRACIÓN SEMANA 16
* Archivo          : IncidenciaViewModel.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/IncidenciaViewModel.kt
* Versión          : V0.1
* Fecha            : 2026-11-14
* Propósito Técnico: Contenedor de estado (ViewModel) para desacoplar la lógica
*                    y persistencia del formulario de RegistroIncidencias ante
*                    cambios de configuración (rotación).
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class IncidenciaViewModel : ViewModel() {

    // Límites de caracteres del formulario
    val maxTitulo = 50
    val maxDescripcion = 200

    // Estados encapsulados (solo el ViewModel puede modificarlos directamente)
    var tituloProblem by mutableStateOf("")
        private set

    var descripcionProblem by mutableStateOf("")
        private set

    var mostrarDialogo by mutableStateOf(false)
        private set

    // Eventos disparados desde la UI
    fun actualizarTitulo(nuevoTitulo: String) {
        if (nuevoTitulo.length <= maxTitulo) {
            tituloProblem = nuevoTitulo
        }
    }

    fun actualizarDescripcion(nuevaDescripcion: String) {
        if (nuevaDescripcion.length <= maxDescripcion) {
            descripcionProblem = nuevaDescripcion
        }
    }

    fun intentarReportar(): Boolean {
        return if (tituloProblem.isNotBlank() && descripcionProblem.isNotBlank()) {
            mostrarDialogo = true
            true
        } else {
            false
        }
    }

    fun cerrarDialogoYLimpiar() {
        mostrarDialogo = false
        tituloProblem = ""
        descripcionProblem = ""
    }
}