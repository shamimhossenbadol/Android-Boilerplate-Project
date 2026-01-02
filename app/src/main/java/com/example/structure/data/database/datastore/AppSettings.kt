package com.example.structure.data.database.datastore

import kotlinx.serialization.Serializable

@Serializable
data class AppSettings(
    val token: String = ""
)