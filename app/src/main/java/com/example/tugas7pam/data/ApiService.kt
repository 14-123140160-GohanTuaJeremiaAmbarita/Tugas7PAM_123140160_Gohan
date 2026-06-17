package com.example.tugas7pam.data

import com.example.tugas7pam.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}
