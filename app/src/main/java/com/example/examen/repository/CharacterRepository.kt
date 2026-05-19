package com.example.examen.repository

import com.example.examen.model.Character
import com.example.examen.network.RetrofitClient

class CharacterRepository {
    private val api = RetrofitClient.instance

    suspend fun getCharacters(): Result<List<Character>> {
        return try {
            Result.success(api.getCharacters())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
