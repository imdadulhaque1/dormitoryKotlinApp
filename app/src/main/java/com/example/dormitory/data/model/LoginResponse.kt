package com.example.dormitory.data.model

data class LoginResponse (
    val accessToken: String,
    val refreshToken: String,
    val username: String,
    val id: Int
)