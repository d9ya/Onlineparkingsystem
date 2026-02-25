package com.example.onlineparkingsystem.view

import android.app.Activity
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
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.onlineparkingsystem.R
import com.example.onlineparkingsystem.ui.theme.Blue
import com.example.onlineparkingsystem.ui.theme.OnlineParkingSystemTheme
import com.example.onlineparkingsystem.ui.theme.Purple40
import com.example.onlineparkingsystem.ui.theme.White


class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OnlineParkingSystemTheme {
                LoginScreen()
            }
        }
    }
}

@Composable
fun LoginScreen() {
    val context = LocalContext.current
    val activity = context as Activity
    val keyboardController = LocalSoftwareKeyboardController.current

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showForgetDialog by remember { mutableStateOf(false) }
    var resetEmail by remember { mutableStateOf("") }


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
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Log in ",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SocialLoginButton(
                    iconRes = R.drawable.img,
                    text = "Facebook",
                    backgroundColor = Color(0xFFE7E7E7),
                    onClick = { Toast.makeText(context, "Facebook login clicked", Toast.LENGTH_SHORT).show() }
                )

                SocialLoginButton(
                    iconRes = R.drawable.img_1,
                    text = "Gmail",
                    backgroundColor = Color(0xFFE7E7E7),
                    onClick = { Toast.makeText(context, "Gmail login clicked", Toast.LENGTH_SHORT).show() }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "OR",
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))



            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.25f)),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White.copy(alpha = 0.85f),
                            unfocusedContainerColor = Color.White.copy(alpha = 0.85f),
                            focusedIndicatorColor = Purple40,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )


                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White.copy(alpha = 0.85f),
                            unfocusedContainerColor = Color.White.copy(alpha = 0.85f),
                            focusedIndicatorColor = Purple40,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )


                    Text(
                        "Forget Password?",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                context.startActivity(
                                    Intent(
                                        context,
                                        ForgetPasswordActivity::class.java
                                    )
                                )
                            },
                        color = Color.White,
                        textAlign = TextAlign.End
                    )

                    Spacer(modifier = Modifier.height(12.dp))


                    Button(
                        onClick = {
                            keyboardController?.hide()
                            if (email.isNotBlank() && password.isNotBlank()) {
                                Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()

                                // Navigate to DashboardActivity
                                context.startActivity(Intent(context, DashboardActivity::class.java))
                                activity.finish() // Prevent going back to login
                            } else {
                                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple40)
                    ) {
                        Text(text = "Login", color = White)
                    }

                    Spacer(modifier = Modifier.height(10.dp))


                    Text(
                        buildAnnotatedString {
                            append("Don't have an account? ")
                            withStyle(style = SpanStyle(
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )) {
                                append("Sign Up")
                            }
                        },
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .clickable {
                                context.startActivity(
                                    Intent(
                                        context,
                                        RegistrationActivity::class.java
                                    )
                                )
                                (context as Activity).finish()
                            },
                        color = Color.White
                    )

                }
            }


        }
    }
}


@Composable
fun SocialLoginButton(
    iconRes: Int,
    text: String,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = text,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = text, color = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    OnlineParkingSystemTheme {
        LoginScreen()
    }
}
