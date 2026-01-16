package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class Merchandise(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("slug")
    val slug: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("price")
    val price: Int,

    @SerializedName("available")
    val available: Boolean,

    @SerializedName("ukuran")
    val ukuran: List<String>,

    @SerializedName("image")
    val image: String
)
