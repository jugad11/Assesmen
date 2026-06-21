package com.juan00005.letsgoldd.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination : NavKey {
    @Serializable
    data object Auth : Destination
    
    @Serializable
    data class Dashboard(val userName: String) : Destination
    
    @Serializable
    data object Favorites : Destination
    
    @Serializable
    data object Profile : Destination

    @Serializable
    data object Inventory : Destination
}
