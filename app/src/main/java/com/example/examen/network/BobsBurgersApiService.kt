package com.example.examen.network

import com.example.examen.model.Character
import retrofit2.http.GET

interface BobsBurgersApiService {
    @GET("characters")
    suspend fun getCharacters(): List<Character>
}
