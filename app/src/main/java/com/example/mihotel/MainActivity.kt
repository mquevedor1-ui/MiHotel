package com.example.mihotel

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PantallaHotel()
        }
    }
}

@Composable
fun PantallaHotel() {

    var tipoSeleccionado by remember {
        mutableStateOf("Personal")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F0EA))
            .padding(16.dp)
    ) {

        Text(
            text = "HOTEL MARIELO",
            fontSize = 34.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF5D4037)
        )

        Text(
            text = "Tu comodidad es nuestra prioridad",
            fontSize = 15.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "Tipo de habitación:",
            fontWeight = FontWeight.Bold
        )

        Row {

            RadioButton(
                selected = tipoSeleccionado == "Personal",
                onClick = {
                    tipoSeleccionado = "Personal"
                }
            )

            Text(
                text = "Personal",
                modifier = Modifier.padding(top = 12.dp)
            )

            RadioButton(
                selected = tipoSeleccionado == "Doble",
                onClick = {
                    tipoSeleccionado = "Doble"
                }
            )

            Text(
                text = "Doble",
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Row {

            RadioButton(
                selected = tipoSeleccionado == "Familiar",
                onClick = {
                    tipoSeleccionado = "Familiar"
                }
            )

            Text(
                text = "Familiar",
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn {

            if (tipoSeleccionado == "Personal") {

                item {

                    TarjetaHabitacion(
                        imagen = R.drawable.habitacion1,
                        nombre = "Habitación Personal",
                        lugar = "Guatemala",
                        precio = "Q 200.00 por noche",
                        descripcion = "Habitación cómoda para una persona",
                        capacidad = "Capacidad: 1 persona",
                        estado = "Disponible",
                        servicios = "WiFi, TV y baño privado"
                    )
                }
            }

            if (tipoSeleccionado == "Doble") {

                item {

                    TarjetaHabitacion(
                        imagen = R.drawable.habitacion2,
                        nombre = "Habitación Doble",
                        lugar = "Zacapa",
                        precio = "Q 300.00 por noche",
                        descripcion = "Ideal para dos personas",
                        capacidad = "Capacidad: 2 personas",
                        estado = "Última habitación",
                        servicios = "WiFi, aire acondicionado y parqueo"
                    )
                }
            }

            if (tipoSeleccionado == "Familiar") {

                item {

                    TarjetaHabitacion(
                        imagen = R.drawable.habitacion1,
                        nombre = "Habitación Familiar",
                        lugar = "Antigua Guatemala",
                        precio = "Q 450.00 por noche",
                        descripcion = "Espacio amplio para familia",
                        capacidad = "Capacidad: 4 personas",
                        estado = "Disponible",
                        servicios = "WiFi, TV, parqueo y desayuno"
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaHabitacion(
    imagen: Int,
    nombre: String,
    lugar: String,
    precio: String,
    descripcion: String,
    capacidad: String,
    estado: String,
    servicios: String
) {

    val contexto = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier.background(Color.White)
        ) {

            Image(
                painter = painterResource(id = imagen),
                contentDescription = "Habitación",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp
                        )
                    )
            )

            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    text = nombre,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3E2723)
                )

                Text(
                    text = lugar,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = precio,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )

                Text(text = descripcion)

                Text(text = capacidad)

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Servicios: $servicios",
                    color = Color.DarkGray
                )

                Text(
                    text = "Estado: $estado",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6D4C41)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {

                        Toast.makeText(
                            contexto,
                            "Solicitud de contacto enviada",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6D4C41)
                    )
                ) {

                    Text("CONTACTAR")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {

                        Toast.makeText(
                            contexto,
                            "Habitación reservada con éxito",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    )
                ) {

                    Text("RESERVAR")
                }
            }
        }
    }
}