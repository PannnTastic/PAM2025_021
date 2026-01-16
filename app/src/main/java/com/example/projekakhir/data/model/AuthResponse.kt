package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName


data class AuthData(
    @SerializedName("token")
    val token: String,

    @SerializedName("refresh_token")
    val refreshToken: String,

    @SerializedName("user")
    val user: User
)