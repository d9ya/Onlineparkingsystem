package com.example.onlineparkingsystem.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.onlineparkingsystem.R
import com.example.onlineparkingsystem.ui.theme.Blue
import com.example.onlineparkingsystem.ui.theme.OnlineParkingSystemTheme

class RegistrationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OnlineParkingSystemTheme {
                RegistrationScreen()
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var vehicle by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var agree by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Blue)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Sign Up",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 70.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.25f)
                    ),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        ParkingField("Full Name", name) { name = it }
                        ParkingField(
                            "Email",
                            email,
                            KeyboardOptions(keyboardType = KeyboardType.Email)
                        ) { email = it }
                        ParkingField(
                            "Phone Number",
                            phone,
                            KeyboardOptions(keyboardType = KeyboardType.Phone)
                        ) { phone = it }
                        ParkingField("Vehicle Number", vehicle) { vehicle = it }
                        ParkingField(
                            "Password",
                            password,
                            visual = PasswordVisualTransformation()
                        ) { password = it }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = agree, onCheckedChange = { agree = it })
                            Text(
                                text = "I agree to Terms & Conditions",
                                color = Color.White,
                                modifier = Modifier.clickable { agree = !agree }
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                when {
                                    name.isBlank() || email.isBlank() ||
                                            phone.isBlank() || vehicle.isBlank() ||
                                            password.isBlank() ->
                                        Toast.makeText(
                                            context,
                                            "Fill all fields",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    !agree ->
                                        Toast.makeText(
                                            context,
                                            "Accept Terms & Conditions",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    else -> {
                                        Toast.makeText(
                                            context,
                                            "Registration Successful",
                                            Toast.LENGTH_LONG
                                        ).show()
                                        // Navigate to LoginActivity
                                        context.startActivity(
                                            Intent(context, LoginActivity::class.java)
                                        )
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Sign Up")
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Already have an account? Login",
                            color = Color.White,
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .clickable {
                                    context.startActivity(
                                        Intent(
                                            context,
                                            LoginActivity::class.java
                                        )
                                    )
                                }
                        )

                    }
                }
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(140.dp)
                        .offset(y = (-70).dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
fun ParkingField(
    label: String,
    value: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visual: VisualTransformation = VisualTransformation.None,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = keyboardOptions,
        visualTransformation = visual,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White.copy(alpha = 0.85f),
            unfocusedContainerColor = Color.White.copy(alpha = 0.85f),
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewRegistration() {
    OnlineParkingSystemTheme {
        RegistrationScreen()
    }
}
