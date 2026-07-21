package com.radman2222.dong.ui.navigation

import androidx.annotation.DrawableRes
import com.radman2222.dong.R

sealed class BottomNavItem(

    val route: String,
    val title: String,

    @DrawableRes
    val icon: Int

) {

    object Home : BottomNavItem(
        "home",
        "Home",
        R.drawable.ic_house
    )

    object Activity : BottomNavItem(
        "activity",
        "Activity",
        R.drawable.ic_square_activity
    )

    object Insights : BottomNavItem(
        "insights",
        "Insights",
        R.drawable.ic_chart_line
    )

    object Settings : BottomNavItem(
        "settings",
        "Settings",
        R.drawable.ic_settings
    )

}