package ru.mixail_akulov.project_1_gs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.templates.kotlin_library.TestKotlinLib
import com.example.templates.android_library.TestAndroidLib
import com.example.templates.feature.domain.FeatureDomain
import com.example.templates.feature.presentation.FeaturePresentation

import ru.mixail_akulov.project_1_gs.ui.theme.Project_1_GSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        TestKotlinLib()
        TestAndroidLib()
        FeatureDomain()
        FeaturePresentation()

        setContent {
            Project_1_GSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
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
    Project_1_GSTheme {
        Greeting("Android")
    }
}