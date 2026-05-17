package com.example.lecturequizconverter.navigation

sealed class Screen(val route: String) {
    data object Input : Screen("input")
    data object Result : Screen("result")
    data object Quiz : Screen("quiz")
    data object Score : Screen("score")
    data object History : Screen("history")
    data object Stats : Screen("stats")
}
