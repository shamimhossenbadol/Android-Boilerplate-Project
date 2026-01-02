package com.example.structure.data.database.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore

val Context.dataStore: DataStore<AppSettings> by dataStore(
    fileName = "settings.json",
    serializer = AppSettingSerializer
)