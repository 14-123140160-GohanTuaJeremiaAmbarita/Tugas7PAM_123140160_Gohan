package com.example.tugas7pam

import android.app.Application
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.tugas7pam.data.ApiService
import com.example.tugas7pam.data.NoteRepository
import com.example.tugas7pam.data.SettingsManager
import com.example.tugas7pam.database.NoteDatabase
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class NoteApplication : Application() {
    private val driver by lazy {
        AndroidSqliteDriver(NoteDatabase.Schema, applicationContext, "notes.db")
    }

    val database by lazy {
        NoteDatabase(driver)
    }

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    private val apiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    val repository by lazy {
        NoteRepository(database, apiService)
    }

    val settingsManager by lazy {
        SettingsManager(applicationContext)
    }
}
