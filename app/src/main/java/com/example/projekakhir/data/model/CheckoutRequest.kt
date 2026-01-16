package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class CheckoutRequest(
    @SerializedName("type")
    val type: String,

    @SerializedName("item_id")
    val itemId: Int,

    @SerializedName("quantity")
    val quantity: Int,

    @SerializedName("payment_method")
    val paymentMethod: String,

    @SerializedName("notes")
    val notes: String? = null,

    @SerializedName("size")
    val size: String? = null
)