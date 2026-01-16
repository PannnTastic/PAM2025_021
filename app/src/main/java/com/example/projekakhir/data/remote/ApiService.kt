package com.example.projekakhir.data.remote

import com.example.projekakhir.data.model.AuthData
import com.example.projekakhir.data.model.Category
import com.example.projekakhir.data.model.CheckoutRequest
import com.example.projekakhir.data.model.Event
import com.example.projekakhir.data.model.LoginRequest
import com.example.projekakhir.data.model.Merchandise
import com.example.projekakhir.data.model.RefreshTokenRequest
import com.example.projekakhir.data.model.RegisterRequest
import com.example.projekakhir.data.model.Statistics
import com.example.projekakhir.data.model.Transaction
import com.example.projekakhir.data.model.UpdateStatusRequest
import com.example.projekakhir.data.model.User
import com.example.projekakhir.utils.ApiResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<AuthData>

    @POST("register")
    suspend fun register(@Body request: RegisterRequest): ApiResponse<AuthData>

    @POST("logout")
    suspend fun logout(): ApiResponse<Unit>

    @POST("refresh")
    suspend fun refreshToken(
        @Body request: RefreshTokenRequest
    ): ApiResponse<AuthData>

    @GET("user")
    suspend fun getUser(): ApiResponse<User>

    //Event
    @GET("events")
    suspend fun getEvents(): ApiResponse<List<Event>>

    @GET("events/{slug}")
    suspend fun getEventBySlug(@Path("slug") slug: String): ApiResponse<Event>

    @GET("events-search")
    suspend fun searchEvents(@Query("q") query: String): ApiResponse<List<Event>>

    //Merchandise
    @GET("merchandises")
    suspend fun getMerchandises(): ApiResponse<List<Merchandise>>

    @GET("merchandises/{slug}")
    suspend fun getMerchandisesBySlug(@Path("slug") slug: String): ApiResponse<Merchandise>

    @GET("merchandises-search")
    suspend fun searchMerchandises(@Query("q") query: String): ApiResponse<List<Merchandise>>

    //User Feature
    @POST("checkout")
    suspend fun checkout(@Body request: CheckoutRequest): ApiResponse<Transaction>

    @GET("my-transactions")
    suspend fun getMyTransactions(): ApiResponse<List<Transaction>>

    //Admin Feature
    //Events
    @Multipart
    @POST("events")
    suspend fun createEvent(
        @Part("nama") nama: RequestBody,
        @Part("description") description: RequestBody,
        @Part("startdate") startDate: RequestBody,
        @Part("enddate") endDate: RequestBody,
        @Part("salestartdate") saleStartDate: RequestBody,
        @Part("saleenddate") saleEndDate: RequestBody,
        @Part("price") price: RequestBody,
        @Part("location") location: RequestBody,
        @Part("categoryid") categoryId: RequestBody,
        @Part image: MultipartBody.Part
    ): ApiResponse<Event>

    @Multipart
    @PUT("events/{slug}")
    suspend fun editEvent(
        @Path("slug") slug: String,
        @Part("nama") nama: RequestBody,
        @Part("description") description: RequestBody,
        @Part("startdate") startDate: RequestBody,
        @Part("enddate") endDate: RequestBody,
        @Part("salestartdate") saleStartDate: RequestBody,
        @Part("saleenddate") saleEndDate: RequestBody,
        @Part("price") price: RequestBody,
        @Part("location") location: RequestBody,
        @Part("categoryid") categoryId: RequestBody,
        @Part image: MultipartBody.Part? = null
    ): ApiResponse<Event>

    @DELETE("events/{slug}")
    suspend fun deleteEvent(@Path("slug") slug: String): ApiResponse<Unit>

    //Merchandise
    @Multipart
    @POST("merchandises")
    suspend fun createMerchandise(
        @Part("nama") nama: RequestBody,
        @Part("description") description: RequestBody,
        @Part("price") price: RequestBody,
        @Part("available") available: RequestBody,
        @Part ukuran: List<MultipartBody.Part>,
        @Part image: MultipartBody.Part
    ): ApiResponse<Merchandise>

    @Multipart
    @PUT("merchandises/{slug}")
    suspend fun editMerchandise(
        @Path("slug") slug: String,
        @Part("nama") nama: RequestBody,
        @Part("description") description: RequestBody,
        @Part("price") price: RequestBody,
        @Part("available") available: RequestBody,
        @Part ukuran: List<MultipartBody.Part>,
        @Part image: MultipartBody.Part? = null
    ): ApiResponse<Merchandise>

    @DELETE("merchandises/{slug}")
    suspend fun deleteMerchandise(@Path("slug") slug: String): ApiResponse<Unit>

    //Categories
    @GET("categories")
    suspend fun getCategories(): ApiResponse<List<Category>>

    @POST("categories")
    suspend fun createCategory(@Body request: Category): ApiResponse<Category>

    @GET("categories/{slug}")
    suspend fun getCategoryBySlug(@Path("slug") slug: String): ApiResponse<Category>

    @PUT("categories/{slug}")
    suspend fun editCategory(@Path("slug") slug: String, @Body request: Category): ApiResponse<Category>

    @DELETE("categories/{slug}")
    suspend fun deleteCategory(@Path("slug") slug: String): ApiResponse<Unit>


    @GET("transactions")
    suspend fun getAllTransactions(): ApiResponse<List<Transaction>>

    @GET("transactions/{id}")
    suspend fun getTransactionsById(@Path("id") id: Int): ApiResponse<Transaction>

    @PATCH("transactions/{id}/status")
    suspend fun updateTransactionStatus(
        @Path("id") id: Int,
        @Body status: UpdateStatusRequest
    ): ApiResponse<Transaction>

    @GET("transactions-statistics")
    suspend fun getTransactionStatistics(): ApiResponse<Statistics>

}