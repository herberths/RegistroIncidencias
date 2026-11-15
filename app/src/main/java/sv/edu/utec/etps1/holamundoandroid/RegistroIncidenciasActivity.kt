/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : MODIFICACIÓN / INTEGRACIÓN SEMANA 16
* Archivo          : RegistroIncidenciasActivity.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/RegistroIncidenciasActivity.kt
* Versión          : V0.14
* Fecha            : 2026-11-14
* Propósito Técnico: Desacoplamiento del estado del formulario y eventos de UI
*                    mediante IncidenciaViewModel (Unidirectional Data Flow).
* ============================================================================
*/
package sv.edu.utec.etps1.holamundoandroid

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import sv.edu.utec.etps1.holamundoandroid.ui.components.SensorAcelerometroCard
import sv.edu.utec.etps1.holamundoandroid.ui.theme.HolaMundoAndroidTheme

class RegistroIncidenciasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HolaMundoAndroidTheme {
                RegistroIncidenciasApp()
            }
        }
    }
}

@Composable
fun RegistroIncidenciasApp(vm: IncidenciaViewModel = viewModel()) {
    val context = LocalContext.current
    val activity = context as? Activity

    // ======================================================
    // VARIABLES SIMULADAS DE USUARIO
    // ======================================================
    val usuarioSimulado = "Antonio Orellana"
    val departamentoSimulado = "Contabilidad"

    // ======================================================
    // ESTADO EXCLUSIVO DE UI (SCROLL)
    // ======================================================
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        // ==================================================
        // SALUDO PERSONALIZADO
        // ==================================================
        Text(
            text = "¡Hola, $usuarioSimulado! 👋",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A1533)
        )

        Text(
            text = "Área: $departamentoSimulado | Soporte IT",
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp,
            color = Color(0xFF1976D2)
        )

        Text(
            text = "Gracias por comunicarte con IT, ¿en qué podemos ayudarte?",
            fontSize = 13.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )

        // ==================================================
        // TABLERO DE DIAGNÓSTICO: SENSOR ACELERÓMETRO (SEMANA 12)
        // ==================================================
        SensorAcelerometroCard(
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // ==================================================
        // CAMPO 1: TÍTULO CONECTADO AL VIEWMODEL
        // ==================================================
        OutlinedTextField(
            value = vm.tituloProblem,
            onValueChange = vm::actualizarTitulo,
            label = { Text("¿Qué problemas estás presentando?") },
            placeholder = { Text("Ej: Cálculo de retenciones de liquidación") },
            supportingText = {
                Text(
                    text = "${vm.tituloProblem.length} / ${vm.maxTitulo} car.",
                    modifier = Modifier.fillMaxWidth(),
                    color = if (vm.tituloProblem.length == vm.maxTitulo) Color.Red else Color.Gray
                )
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ==================================================
        // CAMPO 2: DESCRIPCIÓN CONECTADA AL VIEWMODEL
        // ==================================================
        OutlinedTextField(
            value = vm.descripcionProblem,
            onValueChange = vm::actualizarDescripcion,
            label = { Text("Descríbenos el problema") },
            placeholder = { Text("Ej: Al momento de realizar la liquidación el cálculo de retenciones no es correcto") },
            supportingText = {
                Text(
                    text = "${vm.descripcionProblem.length} / ${vm.maxDescripcion} car.",
                    modifier = Modifier.fillMaxWidth(),
                    color = if (vm.descripcionProblem.length == vm.maxDescripcion) Color.Red else Color.Gray
                )
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 4
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ==================================================
        // BOTONES DE ACCIÓN (CANCELAR Y REPORTAR)
        // ==================================================
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Botón Cancelar
            OutlinedButton(
                onClick = {
                    activity?.finish()
                },
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFC62828)),
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Cancel,
                    contentDescription = "Cancelar",
                    tint = Color(0xFFC62828)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Cancelar")
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Botón Reportar (Delega validación al ViewModel)
            Button(
                onClick = {
                    if (!vm.intentarReportar()) {
                        Toast.makeText(context, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Reportar",
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reportar")
            }
        }
    }

    // ======================================================
    // POPUP DE CONFIRMACIÓN (AlertDialog)
    // ======================================================
    if (vm.mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { /* Modal bloqueante */ },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Éxito",
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.height(40.dp).width(40.dp)
                )
            },
            title = {
                Text(
                    text = "Incidencia Registrada",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5A1533)
                )
            },
            text = {
                Text(
                    text = "Tu número de incidencia es INCD-001.\n\nPronto nos comunicaremos para darle seguimiento a tu solicitud.",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.cerrarDialogoYLimpiar()
                        activity?.finish()
                    }
                ) {
                    Text(
                        text = "Aceptar",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroIncidenciasPreview() {
    HolaMundoAndroidTheme {
        RegistroIncidenciasApp()
    }
}