package com.example.dormitory.data.api

import com.example.dormitory.data.model.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("auth/login")
    suspend fun login(
        @Body body: Map<String, String>
    ): LoginResponse
}

