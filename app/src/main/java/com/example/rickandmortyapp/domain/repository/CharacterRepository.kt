package com.example.rickandmortyapp.domain.repository

import com.example.rickandmortyapp.domain.model.Character

interface CharacterRepository {
    suspend fun getCharacters(): List<Character>
}