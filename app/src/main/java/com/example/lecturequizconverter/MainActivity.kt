package com.example.lecturequizconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lecturequizconverter.data.LectureQuizRepository
import com.example.lecturequizconverter.db.AppDatabase
import com.example.lecturequizconverter.navigation.Screen
import com.example.lecturequizconverter.network.GeminiClient
import com.example.lecturequizconverter.ui.screens.HistoryScreen
import com.example.lecturequizconverter.ui.screens.InputScreen
import com.example.lecturequizconverter.ui.screens.QuizScreen
import com.example.lecturequizconverter.ui.screens.ResultScreen
import com.example.lecturequizconverter.ui.screens.ScoreScreen
import com.example.lecturequizconverter.ui.screens.StatsScreen
import com.example.lecturequizconverter.ui.theme.LectureQuizConverterTheme
import com.example.lecturequizconverter.viewmodel.LectureQuizUiState
import com.example.lecturequizconverter.viewmodel.LectureQuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = LectureQuizRepository(
            apiService = GeminiClient.apiService,
            dao = AppDatabase.getInstance(applicationContext).lectureQuizDao()
        )

        setContent {
            LectureQuizConverterTheme {
                val navController = rememberNavController()
                val lectureQuizViewModel: LectureQuizViewModel = viewModel(
                    factory = LectureQuizViewModel.Factory(
                        apiKey = BuildConfig.GEMINI_API_KEY,
                        repository = repository
                    )
                )

                val uiState by lectureQuizViewModel.uiState.collectAsState()
                val lectureInput by lectureQuizViewModel.lectureInput.collectAsState()
                val quizState by lectureQuizViewModel.quizState.collectAsState()
                val notes by lectureQuizViewModel.notes.collectAsState()
                val stats by lectureQuizViewModel.stats.collectAsState()
                val lastQuizScore by lectureQuizViewModel.lastQuizScore.collectAsState()
                val lastQuizTotal by lectureQuizViewModel.lastQuizTotal.collectAsState()
                val navBackStackEntry by navController.currentBackStackEntryAsState()

                val currentError = (uiState as? LectureQuizUiState.Error)?.message
                val currentRoute = navBackStackEntry?.destination?.route

                NavHost(
                    navController = navController,
                    startDestination = Screen.Input.route
                ) {
                    composable(Screen.Input.route) {
                        InputScreen(
                            lectureText = lectureInput,
                            errorMessage = if (currentRoute == Screen.Input.route) currentError else null,
                            onLectureTextChange = lectureQuizViewModel::updateLectureInput,
                            onGenerate = {
                                lectureQuizViewModel.generate()
                                navController.navigate(Screen.Result.route)
                            },
                            onHistoryClick = { navController.navigate(Screen.History.route) },
                            onStatsClick = { navController.navigate(Screen.Stats.route) }
                        )
                    }

                    composable(Screen.Result.route) {
                        ResultScreen(
                            uiState = uiState,
                            onBack = { navController.popBackStack() },
                            onRetry = lectureQuizViewModel::generate,
                            onStartQuiz = {
                                if (lectureQuizViewModel.startQuiz()) {
                                    navController.navigate(Screen.Quiz.route)
                                }
                            }
                        )
                    }

                    composable(Screen.Quiz.route) {
                        QuizScreen(
                            quizState = quizState,
                            onBack = { navController.popBackStack() },
                            onAnswerSelected = lectureQuizViewModel::selectAnswer,
                            onSubmit = lectureQuizViewModel::submitCurrentQuestion,
                            onNext = {
                                val completed = lectureQuizViewModel.moveToNextQuestion()
                                if (completed) {
                                    navController.navigate(Screen.Score.route)
                                }
                            }
                        )
                    }

                    composable(Screen.Score.route) {
                        ScoreScreen(
                            score = lastQuizScore,
                            total = lastQuizTotal,
                            onRetryQuiz = {
                                lectureQuizViewModel.retryQuiz()
                                navController.navigate(Screen.Quiz.route) {
                                    popUpTo(Screen.Score.route) { inclusive = true }
                                }
                            },
                            onBackToHome = {
                                lectureQuizViewModel.clearResult()
                                navController.navigate(Screen.Input.route) {
                                    popUpTo(Screen.Input.route) { inclusive = false }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable(Screen.History.route) {
                        HistoryScreen(
                            notes = notes,
                            onBack = { navController.popBackStack() },
                            onNoteClick = { noteId ->
                                lectureQuizViewModel.loadSavedNote(noteId)
                                navController.navigate(Screen.Result.route)
                            }
                        )
                    }

                    composable(Screen.Stats.route) {
                        StatsScreen(
                            stats = stats,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
