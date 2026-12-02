/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : MODIFICACIÓN / INTEGRACIÓN SEMANA 18
* Archivo          : IncidenciaViewModel.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/IncidenciaViewModel.kt
* Versión          : V0.2
* Fecha            : 2026-12-01
* Propósito Técnico: Conexión de IncidenciaViewModel con AppDatabase (Room)
*                    usando viewModelScope.launch y Flow reactivo.
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class IncidenciaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).incidenciaDao()

    // Lista reactiva observada desde Room/SQLite
    val incidenciasGuardadas: StateFlow<List<Incidencia>> = dao.listar()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Límites de caracteres del formulario
    val maxTitulo = 50
    val maxDescripcion = 200

    // Estados encapsulados del formulario
    var tituloProblem by mutableStateOf("")
        private set

    var descripcionProblem by mutableStateOf("")
        private set

    var mostrarDialogo by mutableStateOf(false)
        private set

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

    fun intentarReportar(usuario: String, departamento: String): Boolean {
        if (tituloProblem.isBlank() || descripcionProblem.isBlank()) {
            return false
        }

        val nuevaIncidencia = Incidencia(
            titulo = tituloProblem.trim(),
            descripcion = descripcionProblem.trim(),
            usuario = usuario,
            departamento = departamento
        )

        // Inserción asíncrona en Room fuera del hilo principal
        viewModelScope.launch {
            dao.insertar(nuevaIncidencia)
            mostrarDialogo = true
        }
        return true
    }

    fun cerrarDialogoYLimpiar() {
        mostrarDialogo = false
        tituloProblem = ""
        descripcionProblem = ""
    }
}