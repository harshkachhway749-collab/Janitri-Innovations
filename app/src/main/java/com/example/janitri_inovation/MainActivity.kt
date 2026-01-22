package com.example.janitri_inovation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.janitri_inovation.ui.Data.VitalUiModel
import com.example.janitri_inovation.ui.VitalsScreen
import com.example.janitri_inovation.ui.VitalsViewModel
import com.example.janitri_inovation.ui.theme.Janitri_InovationTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val openAddDialog = intent.getBooleanExtra("open_add_dialog", false)

        setContent {

            Janitri_InovationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val viewModel: VitalsViewModel = viewModel()
                    val vitalsList by viewModel.vitals.collectAsState()

                    VitalsScreen(
                        modifier = Modifier.padding(innerPadding),
                        vitalsList = vitalsList,
                        onAddVital = { viewModel.addVital(it) },
                        onDeleteVital = { viewModel.deleteVital(it) },
                        onUpdateVital = { viewModel.updateVital(it) }
                    )


                }
            }
        }
    }
}


//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Janitri_InovationTheme {
//
//    }
//}