package com.example.onlineparkingsystem.view

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.onlineparkingsystem.R
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SplashBody()
        }
    }
}

@Composable
fun SplashBody() {
    val context = LocalContext.current
    val activity = context as Activity

    LaunchedEffect(Unit) {
        delay(3000) // Wait 3 seconds

        // TODO: Replace this with your actual logic
        // For example: check if user is logged in
        val isUserLoggedIn = false // just an example

        val intent = if (isUserLoggedIn) {
            Intent(context, LoginActivity::class.java)
        } else {
            Intent(context, RegistrationActivity::class.java)
        }

        context.startActivity(intent)
        activity.finish()
    }

    Box(
        modifier = Modifier.fillMaxSize() // Full screen
    ) {
        // Full-screen background image
        Image(
            painter = painterResource(R.drawable.image),
            contentDescription = "Splash Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop // Fill without distortion
        )

        // Circular progress indicator overlayed
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            CircularProgressIndicator(
                color = Color.Blue,
                modifier = Modifier.padding(bottom = 50.dp)
            )
        }
    }
}

@Preview
@Composable
fun SplashPreview() {
    SplashBody()
}