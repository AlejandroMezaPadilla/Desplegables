package com.example.desplegables

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.desplegables.ui.theme.DesplegablesTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DesplegablesTheme {
                PantallaSeleccion()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSeleccion() {

    // controla si el menú está abierto o cerrado
    var expandido by remember { mutableStateOf(false) }

    // guarda la opción seleccionada
    var opcionSeleccionada by remember {
        mutableStateOf("Selecciona una opción")
    }

    // lista de opciones
    val opciones = listOf(
        "Opción A",
        "Opción B",
        "Opción C"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // contenedor del menú desplegable
        ExposedDropdownMenuBox(

            expanded = expandido,

            onExpandedChange = {
                expandido = !expandido
            }

        ) {

            // campo del menú
            OutlinedTextField(

                value = opcionSeleccionada,

                onValueChange = {},

                readOnly = true,

                label = {
                    Text(text = "Elige una opción")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expandido
                    )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            // menú desplegable
            ExposedDropdownMenu(

                expanded = expandido,

                onDismissRequest = {
                    expandido = false
                }

            ) {

                // recorrer opciones
                opciones.forEach { opcion ->

                    DropdownMenuItem(

                        text = {
                            Text(text = opcion)
                        },

                        onClick = {

                            opcionSeleccionada = opcion

                            expandido = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantalla() {

    DesplegablesTheme {
        PantallaSeleccion()
    }
}