package com.example.rickandmorty.core.model

data class Location(
    val id: Int,
    val name: String,
    val type: String,
    val dimension: String,
    val residentsIds: List<Int>,
)
