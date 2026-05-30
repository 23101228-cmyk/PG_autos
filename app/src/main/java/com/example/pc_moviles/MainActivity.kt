package com.example.pc_moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pc_moviles.ui.theme.PC_MovilesTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PC_MovilesTheme {
                PC01App()
            }
        }
    }
}

@Composable
fun PC01App() {
    var pantallaActual by remember { mutableStateOf("menu") }

    when (pantallaActual) {
        "menu" -> MenuPrincipal(
            irAgua = { pantallaActual = "agua" },
            irActividad = { pantallaActual = "actividad" },
            irAutos = { pantallaActual = "autos" }
        )

        "agua" -> CalculadoraAguaScreen(

            volver = { pantallaActual = "menu" }
        )

        "actividad" -> ActividadFisicaScreen(
            volver = { pantallaActual = "menu" }
        )

        "autos" -> CatalogoAutosScreen(

            volver = { pantallaActual = "menu" }
        )
    }
}

@Composable
fun MenuPrincipal(
    irAgua: () -> Unit,
    irActividad: () -> Unit,
    irAutos: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "PC01 - Desarrollo de Aplicaciones Móviles",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = irAgua,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculadora de consumo de agua")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = irActividad,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registro de actividad física")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = irAutos,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Catálogo de autos deportivos")
        }
    }
}

@Composable
fun PantallaTemporal(
    titulo: String,
    volver: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = volver) {
            Text("Volver al menú principal")
        }
    }
}
@Composable
fun CalculadoraAguaScreen(volver: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var pesoTexto by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    val generos = listOf("Masculino", "Femenino", "Sin especificar")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculadora de consumo de agua",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = pesoTexto,
            onValueChange = { pesoTexto = it },
            label = { Text("Peso corporal en kg") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Género")

        generos.forEach { opcion ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = genero == opcion,
                    onClick = { genero = opcion }
                )
                Text(opcion)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val peso = pesoTexto.toDoubleOrNull()

                if (nombre.isBlank() || pesoTexto.isBlank() || genero.isBlank()) {
                    mensajeError = "Todos los campos son obligatorios"
                    resultado = ""
                } else if (peso == null) {
                    mensajeError = "El peso debe ser un número válido"
                    resultado = ""
                } else if (peso < 5 || peso > 200) {
                    mensajeError = "El peso debe estar entre 5 y 200 kg"
                    resultado = ""
                } else {
                    val factor = when (genero) {
                        "Masculino" -> 1.02
                        "Femenino" -> 1.01
                        else -> 1.00
                    }

                    val litros = peso * 0.035 * factor
                    resultado = "$nombre debe beber aproximadamente %.2f litros de agua al día".format(litros)
                    mensajeError = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }

        if (mensajeError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (resultado.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(resultado)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = volver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al menú principal")
        }
    }
}

@Composable
fun ActividadFisicaScreen(volver: () -> Unit) {
    var actividadSeleccionada by remember { mutableStateOf("") }
    var duracionTexto by remember { mutableStateOf("") }
    var intensidad by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    val actividades = listOf("Correr", "Caminar", "Nadar", "Ciclismo", "Yoga")
    val intensidades = listOf("Baja", "Media", "Alta")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Registro de actividad física",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Tipo de actividad")

        actividades.forEach { actividad ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = actividadSeleccionada == actividad,
                    onClick = { actividadSeleccionada = actividad }
                )
                Text(actividad)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = duracionTexto,
            onValueChange = { duracionTexto = it },
            label = { Text("Duración en minutos") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Intensidad")

        intensidades.forEach { opcion ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = intensidad == opcion,
                    onClick = { intensidad = opcion }
                )
                Text(opcion)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val duracion = duracionTexto.toIntOrNull()

                if (actividadSeleccionada.isBlank() || duracionTexto.isBlank() || intensidad.isBlank()) {
                    mensajeError = "Todos los campos son obligatorios"
                    resultado = ""
                } else if (duracion == null) {
                    mensajeError = "La duración debe ser un número entero"
                    resultado = ""
                } else if (duracion <= 0) {
                    mensajeError = "La duración debe ser positiva"
                    resultado = ""
                } else {
                    val caloriasPorMinuto = when (actividadSeleccionada) {
                        "Correr" -> 10
                        "Caminar" -> 5
                        "Nadar" -> 8
                        "Ciclismo" -> 7
                        else -> 4
                    }

                    val factor = when (intensidad) {
                        "Baja" -> 0.8
                        "Media" -> 1.0
                        else -> 1.2
                    }

                    val calorias = caloriasPorMinuto * duracion * factor
                    resultado = "Calorías quemadas: %.2f kcal".format(calorias)
                    mensajeError = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular calorías")
        }

        if (mensajeError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (resultado.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(resultado)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = volver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al menú principal")
        }
    }
}
data class AutoDeportivo(
    val marca: String,
    val modelo: String,
    val precio: Double,
    val imagenUrl: String
)
@Composable
fun CatalogoAutosScreen(volver: () -> Unit) {
    val autos = listOf(
        AutoDeportivo(
            marca = "Aston Martin",
            modelo = "V8 Automatic",
            precio = 280000.0,
            imagenUrl = "https://images.unsplash.com/photo-1542362567-b07e54358753"
        ),
        AutoDeportivo(
            marca = "Lamborghini",
            modelo = "Huracán",
            precio = 250000.0,
            imagenUrl = "https://images.unsplash.com/photo-1511919884226-fd3cad34687c"
        ),
        AutoDeportivo(
            marca = "Porsche",
            modelo = "911 Turbo S",
            precio = 230000.0,
            imagenUrl = "https://images.unsplash.com/photo-1503376780353-7e6692767b70"
        ),
        AutoDeportivo(
            marca = "McLaren",
            modelo = "720S",
            precio = 300000.0,
            imagenUrl = "https://images.unsplash.com/photo-1555353540-64580b51c258"
        ),
        AutoDeportivo(
            marca = "Chevrolet",
            modelo = "Corvette Z06",
            precio = 120000.0,
            imagenUrl = "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7"
        )
    )

    val total = autos.sumOf { it.precio }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Catálogo de autos deportivos",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(autos) { auto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        AsyncImage(
                            model = auto.imagenUrl,
                            contentDescription = auto.modelo,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "${auto.marca} ${auto.modelo}",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "Precio aproximado: $${"%.2f".format(auto.precio)}"
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Costo total: $${"%.2f".format(total)}",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = volver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver al menú principal")
                }
            }
        }
    }
}
