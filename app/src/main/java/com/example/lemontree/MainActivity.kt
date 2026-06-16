package com.example.lemontree

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemontree.ui.theme.LemonTreeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonTreeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LemonApp() // ✅ ganti dari Greeting ke LemonApp
                }
            }
        }
    }
}

// ❌ Greeting udah nggak dipakai, boleh dihapus
// (kalau mau disimpan juga gapapa, tapi nggak kepake)

@Composable
fun LemonApp() {

    var step by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }
    var squeezeTarget by remember { mutableStateOf((2..4).random()) }

    val imageRes = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val textRes = when (step) {
        1 -> R.string.lemon_select
        2 -> R.string.lemon_squeeze
        3 -> R.string.lemon_drink
        else -> R.string.lemon_restart
    }

    val contentDesc = when (step) {
        1 -> R.string.lemon_tree_content_description
        2 -> R.string.lemon_content_description
        3 -> R.string.lemonade_content_description
        else -> R.string.empty_glass_content_description
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(textRes),
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(imageRes),
            contentDescription = stringResource(contentDesc),
            modifier = Modifier
                .border(2.dp, Color(105, 205, 216), RoundedCornerShape(4.dp))
                .padding(8.dp)
                .clickable {
                    when (step) {
                        1 -> {
                            step = 2
                            squeezeTarget = (2..4).random()
                            squeezeCount = 0
                        }
                        2 -> {
                            squeezeCount++
                            if (squeezeCount >= squeezeTarget) {
                                step = 3
                            }
                        }
                        3 -> step = 4
                        4 -> step = 1
                    }
                }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LemonPreview() {
    LemonTreeTheme {
        LemonApp()
    }
}