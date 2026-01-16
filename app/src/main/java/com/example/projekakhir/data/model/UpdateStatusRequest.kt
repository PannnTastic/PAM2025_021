package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class UpdateStatusRequest(
    @SerializedName("status")
    val status: String
)
