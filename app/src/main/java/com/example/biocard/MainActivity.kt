package com.example.biocard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.biocard.ui.theme.BioCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BioCardTheme {
                Scaffold(modifier = Modifier.statusBarsPadding()) { innerPadding ->
                    BioCard(
                        name = "Hellen Pacheco",
                        role = "Instructor",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BioCard(name: String, role: String, modifier: Modifier = Modifier) {
    Row {
        Image (
            painter = painterResource(R.drawable.bitmoji_hi_small),
            contentDescription = "bitmoji",
            modifier = Modifier.size(128.dp)
        )
        Column {
            Text(
                text = name,
                fontSize = 30.sp,
                color = Color.Red,
                modifier = modifier
            )
            Text(
                text = role,
                fontSize = 25.sp,
                color = Color.Blue,
                modifier = modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BioCardTheme {
        BioCard("Hellen Pacheco", role = "Instructor")
    }
}