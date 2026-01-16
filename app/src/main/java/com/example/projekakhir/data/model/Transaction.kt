package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class Transaction(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("type")
    val type: String,

    @SerializedName("status")
    val status: String,

    @SerializedName("details")
    val details: TransactionDetails,

    @SerializedName("created_at")
    val createdAt: String
)

data class TransactionDetails(
    @SerializedName("user")
    val user: TransactionUser,

    @SerializedName("event")
    val event: TransactionEvent? = null,

    @SerializedName("merchandise")
    val merchandise: TransactionMerchandise? = null,

    @SerializedName("order")
    val order: TransactionOrder,

    @SerializedName("payment")
    val payment: TransactionPayment
)

data class TransactionUser(
    @SerializedName("name")
    val name: String,

    @SerializedName("email")
    val email: String
)

data class TransactionEvent(
    @SerializedName("name")
    val name: String,

    @SerializedName("id")
    val id: Int
)

data class TransactionMerchandise(
    @SerializedName("name")
    val name: String,

    @SerializedName("id")
    val id: Int,

    @SerializedName("size")
    val size: String?
)

data class TransactionOrder(
    @SerializedName("quantity")
    val quantity: Int,

    @SerializedName("size")
    val size: String?
)

data class TransactionPayment(
    @SerializedName("total_amount")
    val totalAmount: Int,

    @SerializedName("method")
    val method: String? = null
)