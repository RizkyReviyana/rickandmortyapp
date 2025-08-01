package com.example.rickandmortyapp.data.repository

import com.example.rickandmortyapp.data.remote.ApiService
import com.example.rickandmortyapp.domain.model.Character
import com.example.rickandmortyapp.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CharacterRepository {

    override suspend fun getCharacters(): List<Character> {
        return apiService.getCharacters().results.map {
            Character(
                id = it.id,
                name = it.name,
                status = it.status,
                image = it.image
            )
        }
    }
}