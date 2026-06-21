package com.juan00005.fittrack.navigation

const val KEY_ID_DATA = "idData"

sealed class Screen(val route: String) {
    data object Home : Screen("mainScreen")
    data object FormBaru : Screen("detailScreen")
    data object FormUbah : Screen("detailScreen/{$KEY_ID_DATA}") {
        fun withId(id: Long) = "detailScreen/$id"
    }
    data object About : Screen("aboutScreen")
}
