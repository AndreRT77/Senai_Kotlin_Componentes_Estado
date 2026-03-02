package com.aulaandroid.componentesestado

import android.R.attr.contentDescription
import android.R.attr.value
import android.graphics.drawable.Icon
import android.os.Bundle
import android.util.Log
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulaandroid.componentesestado.ui.theme.ComponentesEstadoTheme
import com.aulaandroid.componentesestado.ui.theme.Righteous

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesEstadoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

//                   BasicComponentsScreen(
//                       modifier = Modifier.padding(innerPadding)
//                   )
                    TestesEstadosScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BasicComponentsScreen(modifier: Modifier = Modifier){
    Column(modifier
        .fillMaxSize()
        .background(Color(red = 239, green = 247, blue = 207))
    ) {
        Text(text = "Aulas Android",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3DDC84),
            fontFamily = FontFamily.Serif,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End,
            letterSpacing = 4.sp
        )
        Text(
            text = "com Jetpack compose",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(red = 66, green = 133, blue = 244),
            fontFamily = Righteous,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComponentesEstadoTheme {
        Greeting("Android")
    }
}
@Composable
fun TestesEstadosScreen(modifier: Modifier = Modifier) {
    var backgroundColor by remember {
        mutableStateOf(Color(100, 100, 100, 255))
    }
    Column(
        modifier = modifier
            .background(backgroundColor)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {


        var Nome by remember {
            mutableStateOf("")
        }
        var Idade by remember {
            mutableStateOf("")
        }

        var email by remember {
            mutableStateOf(value = "Batata@gmail.com")
        }
        var JCompose by remember {
            mutableStateOf( false)
        }
        var xml by remember {
            mutableStateOf(false
            )
        }
        var sOperacional by remember {
            mutableStateOf("")
        }
        TextField(
            value = Nome,
            onValueChange = { novoValor ->
                Log.i("Teste", novoValor)

                Nome = novoValor
            } ,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            placeholder = {Text(text = "Digite seu nome e sobrenome")},
            label = {Text(text = "Nome Completo")},
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Person Icon",
                    tint = Color(red = 38, green = 0, blue = 255, alpha = 255)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Icon",
                    tint = Color(red = 38, green = 0, blue = 255, alpha = 255)

                )
            }

        )
        TextField(
            value = Idade,
            onValueChange = { novoValor ->
                Log.i("Teste", novoValor)

                Idade = novoValor
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = {
                Text(text = "Idade")
            },
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color(red = 54, green = 0, blue = 255, alpha = 255),
                unfocusedTextColor = Color(157, 0, 0, 255),
                unfocusedPlaceholderColor = Color(0, 0, 255, 255)

            ),
            singleLine = true,
            shape = RoundedCornerShape(topStart = 20.dp, bottomEnd = 20.dp)
        )
        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {Text(text = "Digite seu nome e sobrenome")},
            label = {Text(text = "Nome Completo")},
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(red = 54, green = 0, blue = 255, alpha = 255),
                unfocusedTextColor = Color(157, 0, 0, 255),
                unfocusedPlaceholderColor = Color(0, 0, 255, 255),
                focusedBorderColor = Color(78, 64, 189, 255),
                unfocusedBorderColor = Color(76, 0, 255, 255)
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = JCompose,
                onCheckedChange = {JCompose = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(red = 54, green = 0, blue = 255, alpha = 255),
                    uncheckedColor = Color(157, 0, 0, 255)
                )
            )
            Text(text = "Jetpack Compose")
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = xml,
                onCheckedChange = {xml = it},
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(red = 54, green = 0, blue = 255, alpha = 255),
                    uncheckedColor = Color(157, 0, 0, 255)
                )

            )
            Text(text = "XML")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = sOperacional == "android",
                onClick = {sOperacional = "android" }
            )
            Text(text = "Android")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = sOperacional == "ios",
                onClick = {sOperacional = "ios"}

            )
            Text(text = "IOS")
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = sOperacional == "aPhone",
                onClick = {sOperacional = "aPhone"}

            )
            Text(text = "Windows Phone")
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ){
            Button(
                onClick = {
                    backgroundColor = Color(138, 63, 63, 255)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(red = 141, green = 0, blue = 0, alpha = 255),
                    contentColor = Color(0, 0, 0, 255)
                ),
                border = BorderStroke(width = 4.dp, color = Color.Black),
                shape = RoundedCornerShape(topEnd = 10.dp, bottomEnd = 10.dp)

            )  {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Star Icon"
                )
                Text(text = "Clique aqui")
            }
            OutlinedButton(
                onClick = {backgroundColor = Color(red = 88, green = 61, blue = 210, alpha = 255) }
            ) {
                Text(text = "Outro botão")
            }


        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            var favoritado by remember {
                mutableStateOf(false)
            }
            if(favoritado){
            Icon(
                modifier = Modifier.clickable{
                  favoritado = false
                },
                imageVector = Icons.Default.Favorite,
                contentDescription = "Favorite Icon"
            )}else {
                Icon(
                    modifier = Modifier.clickable{
                        favoritado = true
                    },
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite border icon"
                )
            }
        }
    }
}