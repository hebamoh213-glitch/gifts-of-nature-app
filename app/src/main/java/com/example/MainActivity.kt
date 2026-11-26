package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core.ProgressRepository
import com.example.core.SpeechHelper
import com.example.ui.MainViewModel
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.lesson1.Lesson1ModuleScreen
import com.example.ui.screens.lesson2.Lesson2ModuleScreen
import com.example.ui.theme.OurWorldTheme

const val ROUTE_HOME = "home"
const val ROUTE_LESSON_1 = "lesson1"
const val ROUTE_LESSON_2 = "lesson2"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OurWorldTheme {
                OurWorldApp()
            }
        }
    }
}

@Composable
fun OurWorldApp() {
    val context = LocalContext.current
    val repository = remember { ProgressRepository(context.applicationContext) }
    val viewModel: MainViewModel = viewModel(factory = MainViewModel.Factory(repository))
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()

    val speechHelper = remember { SpeechHelper(context.applicationContext) }
    val speechState by speechHelper.state.collectAsStateWithLifecycle()

    DisposableEffect(Unit) {
        onDispose {
            speechHelper.shutdown()
        }
    }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ROUTE_HOME
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(
                progressState = progressState,
                onOpenLesson1 = { navController.navigate(ROUTE_LESSON_1) },
                onOpenLesson2 = { navController.navigate(ROUTE_LESSON_2) },
                onResetLesson1 = { viewModel.resetLesson1Progress() },
                onResetLesson2 = { viewModel.resetLesson2Progress() }
            )
        }

        composable(ROUTE_LESSON_1) {
            Lesson1ModuleScreen(
                progress = progressState.lesson1,
                speechHelper = speechHelper,
                speechState = speechState,
                onMarkSectionComplete = { viewModel.markLesson1SectionComplete(it) },
                onSaveFinalTest = { total, correct -> viewModel.saveLesson1FinalTest(total, correct) },
                onNavigateHome = {
                    speechHelper.stop()
                    navController.popBackStack(ROUTE_HOME, inclusive = false)
                }
            )
        }

        composable(ROUTE_LESSON_2) {
            Lesson2ModuleScreen(
                progress = progressState.lesson2,
                writingDraft = progressState.lesson2WritingDraft,
                speechHelper = speechHelper,
                speechState = speechState,
                onMarkSectionComplete = { viewModel.markLesson2SectionComplete(it) },
                onSaveWritingDraft = { viewModel.saveLesson2WritingDraft(it) },
                onSaveFinalTest = { total, correct -> viewModel.saveLesson2FinalTest(total, correct) },
                onNavigateHome = {
                    speechHelper.stop()
                    navController.popBackStack(ROUTE_HOME, inclusive = false)
                }
            )
        }
    }
}
