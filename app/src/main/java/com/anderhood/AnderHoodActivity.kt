package com.anderhood

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.anderhood.presentation.products.ProductListScreen
import com.anderhood.ui.theme.AnderHoodTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AnderHoodActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnderHoodTheme {
                ProductListScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AnderHoodTheme {
    }
}
