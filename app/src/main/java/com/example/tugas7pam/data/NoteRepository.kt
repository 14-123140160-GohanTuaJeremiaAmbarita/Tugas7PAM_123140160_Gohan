package com.example.tugas7pam.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.tugas7pam.database.NoteDatabase
import com.example.tugas7pam.database.NoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NoteRepository(
    private val database: NoteDatabase,
    private val apiService: ApiService
) {
    private val queries = database.noteEntityQueries

    fun getAllNotes(): Flow<List<NoteEntity>> =
        queries.selectAll().asFlow().mapToList(Dispatchers.IO)

    fun searchNotes(query: String): Flow<List<NoteEntity>> =
        queries.searchNotes(query, query).asFlow().mapToList(Dispatchers.IO)

    suspend fun insertNote(title: String, content: String, category: String, amount: Double) {
        withContext(Dispatchers.IO) {
            queries.insertNote(title, content, category, amount, System.currentTimeMillis())
        }
    }

    suspend fun updateNote(id: Long, title: String, content: String, category: String, amount: Double) {
        withContext(Dispatchers.IO) {
            queries.updateNote(title, content, category, amount, System.currentTimeMillis(), id)
        }
    }

    suspend fun deleteNote(id: Long) {
        withContext(Dispatchers.IO) {
            queries.deleteNote(id)
        }
    }

    suspend fun syncWithServer() {
        withContext(Dispatchers.IO) {
            try {
                val posts = apiService.getPosts()
                posts.take(10).forEach { post ->
                    queries.insertNote(
                        title = post.title,
                        content = post.body,
                        category = "Sync",
                        amount = 0.0,
                        timestamp = System.currentTimeMillis()
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
