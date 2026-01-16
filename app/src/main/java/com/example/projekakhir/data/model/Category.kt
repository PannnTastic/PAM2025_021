package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    @SerializedName("id")
    val id: Int,

    @SerializedName("category")
    val category: String,

    @SerializedName("slug")
    val slug: String

)
