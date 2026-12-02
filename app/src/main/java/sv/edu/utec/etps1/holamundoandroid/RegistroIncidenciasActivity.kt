/*
* ============================================================================
* CONTROL DE VERSIONES
* ============================================================================
* Estado           : MODIFICACIÓN / INTEGRACIÓN SEMANA 18
* Archivo          : RegistroIncidenciasActivity.kt
* Ruta             : app/src/main/java/sv/edu/utec/etps1/holamundoandroid/RegistroIncidenciasActivity.kt
* Versión          : V0.15
* Fecha            : 2026-12-01
* Propósito Técnico: Persistencia local de incidencias con Room y visualización
*                    en tiempo real del historial guardado en SQLite.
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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

    // Variables simuladas de usuario
    val usuarioSimulado = "Antonio Orellana"
    val departamentoSimulado = "Contabilidad"

    // Lista persistente observada desde Room (SQLite)
    val listaIncidencias by vm.incidenciasGuardadas.collectAsState()

    // Estado exclusivo de UI (Scroll)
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

        // Saludo personalizado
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

        // Tablero de diagnóstico: Sensor Acelerómetro (Semana 12)
        SensorAcelerometroCard(
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Campo 1: Título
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

        // Campo 2: Descripción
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

        Spacer(modifier = Modifier.height(16.dp))

        // Botones de acción (Cancelar y Reportar)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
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

            Button(
                onClick = {
                    val guardado = vm.intentarReportar(
                        usuario = usuarioSimulado,
                        departamento = departamentoSimulado
                    )
                    if (!guardado) {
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

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))

        // ======================================================
        // LISTADO PERSISTENTE DESDE ROOM / SQLITE (SEMANA 18)
        // ======================================================
        Text(
            text = "Incidencias Guardadas (${listaIncidencias.size})",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5A1533),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (listaIncidencias.isEmpty()) {
            Text(
                text = "Aún no hay incidencias registradas en la base local.",
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )
        } else {
            listaIncidencias.forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "INCD-${item.id.toString().padStart(3, '0')} · ${item.titulo}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFF5A1533)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.descripcion,
                            fontSize = 13.sp,
                            color = Color.DarkGray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Reportado por: ${item.usuario} (${item.departamento})",
                            fontSize = 11.sp,
                            color = Color(0xFF1976D2)
                        )
                    }
                }
            }
        }
    }

    // PopUp de confirmación
    if (vm.mostrarDialogo) {
        val ultimoId = listaIncidencias.firstOrNull()?.id ?: 1
        AlertDialog(
            onDismissRequest = { /* Modal bloqueante */ },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Éxito",
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier
                        .height(40.dp)
                        .width(40.dp)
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
                    text = "Tu número de incidencia es INCD-${ultimoId.toString().padStart(3, '0')}.\n\nSe ha guardado en la base de datos local.",
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.cerrarDialogoYLimpiar()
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