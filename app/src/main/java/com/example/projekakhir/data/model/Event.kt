package com.example.projekakhir.data.model

import com.google.gson.annotations.SerializedName

data class Event(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("slug")
    val slug: String,

    @SerializedName("start_date")
    val startDate: String,

    @SerializedName("end_date")
    val endDate: String,

    @SerializedName("sale_start_date")
    val saleStartDate: String,

    @SerializedName("sale_end_date")
    val saleEndDate: String,


    @SerializedName("price")
    val price: Int,

    @SerializedName("location")
    val location: String,

    @SerializedName("image")
    val image: String?,

    @SerializedName("category_id")
    val categoryId: Int,

    @SerializedName("category")
    val category: Category?
)

