package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class Statistics(
    @SerializedName("total_transactions")
    val total: Int,

    @SerializedName("success_transactions")
    val success: Int,

    @SerializedName("pending_transactions")
    val pending: Int,

    @SerializedName("failed_transactions")
    val failed: Int
)
