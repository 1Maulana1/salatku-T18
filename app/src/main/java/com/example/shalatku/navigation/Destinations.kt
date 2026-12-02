package com.example.shalatku.navigation

import kotlinx.serialization.Serializable

// Top-level destinations (each has a Navigation Bar item).
@Serializable object Home
@Serializable object Tracker
@Serializable object Tasbih

// Named `Log` as the assignment specifies. MainActivity does not import
// android.util.Log, so there is no collision and no alias/rename is needed.
@Serializable object Log

// Secondary destination: only reachable from Tracker, hides the bottom bar.
@Serializable data class PrayerDetail(val name: String)
