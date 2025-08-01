package com.example.rickandmortyapp.data.remote

import com.google.gson.annotations.SerializedName

// Pastikan "results" didefinisikan sebagai List<CharacterResult>
data class CharacterResponse(
    @SerializedName("results")
    val results: List<CharacterResult>
)

data class CharacterResult(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("image")
    val image: String
)