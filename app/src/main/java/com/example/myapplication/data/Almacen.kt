package com.example.myapplication.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

//archivo dentro del móvil donde se guardan datos clave → valor
val Context.almacen: DataStore<Preferences> by preferencesDataStore(name = "roquigames")