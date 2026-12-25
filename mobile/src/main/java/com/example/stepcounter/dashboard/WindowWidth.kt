package com.example.stepcounter.dashboard

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

val WindowWidthSizeClass.isNotCompact: Boolean
    get() = this != WindowWidthSizeClass.Compact

val WindowWidthSizeClass.label: String
    get() = when (this) {
        WindowWidthSizeClass.Compact -> "Compact"
        WindowWidthSizeClass.Medium -> "Medium"
        WindowWidthSizeClass.Expanded -> "Expanded"
        else -> "Unknown"
    }
