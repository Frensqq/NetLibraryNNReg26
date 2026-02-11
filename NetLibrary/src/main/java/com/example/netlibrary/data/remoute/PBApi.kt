package com.example.netlibrary.data.remoute

import com.example.netlibrary.domain.model.OTPReq
import com.example.netlibrary.domain.model.OTPReqResponse
import com.example.netlibrary.domain.model.OTPRes
import com.example.netlibrary.domain.model.OTPResResponse
import com.example.netlibrary.domain.model.Product
import com.example.netlibrary.domain.model.Project
import com.example.netlibrary.domain.model.RequestAuth
import com.example.netlibrary.domain.model.RequestCart
import com.example.netlibrary.domain.model.RequestOrder
import com.example.netlibrary.domain.model.RequestProject
import com.example.netlibrary.domain.model.RequestRegister
import com.example.netlibrary.domain.model.RequestUser
import com.example.netlibrary.domain.model.ResponseAuth
import com.example.netlibrary.domain.model.ResponseCart
import com.example.netlibrary.domain.model.ResponseOrder
import com.example.netlibrary.domain.model.ResponseRegister
import com.example.netlibrary.domain.model.ResponsesNews
import com.example.netlibrary.domain.model.ResponsesOrders
import com.example.netlibrary.domain.model.ResponsesProduct
import com.example.netlibrary.domain.model.ResponsesProject
import com.example.netlibrary.domain.model.User
import com.example.netlibrary.domain.model.UsersAuth
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.Path
import retrofit2.http.Query

interface PBApi {

    @POST("collections/users/records")
    suspend fun register(@Body request: RequestRegister): ResponseRegister

    @GET("collections/users/records/{id_user}")
    suspend fun getUser(@Path("id_user") id_user: String): User

    @PATCH("collections/users/records/{id_user}")
    suspend fun patchUser(@Path("id_user") id_user: String, @Body request: RequestUser): User

    @POST("collections/users/auth-with-password")
    suspend fun authorization(@Body request: RequestAuth): ResponseAuth

    @GET("collections/_authOrigins/records")
    suspend fun getToken(): UsersAuth

    @DELETE("collections/_authOrigins/records/{id_token}")
    suspend fun deleteUser(@Path("id_token") id_token: String): Unit

    @GET("collections/news/records")
    suspend fun getNews(): ResponsesNews

    @GET("collections/products/records")
    suspend fun getProducts(@Query("filter") filter: String? = null): ResponsesProduct

    @GET("collections/products/records/{id_product}")
    suspend fun getProduct(@Path("id_product") id_product: String): Product

    @GET("collections/project/records")
    suspend fun getProject(): ResponsesProject

    @Multipart
    @POST("collections/project/records")
    suspend fun postProject(
        @PartMap request: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part image: MultipartBody.Part? = null
    ): Project

    @POST("collections/cart/records")
    suspend fun postCart(@Body request: RequestCart): ResponseCart

    @PATCH("collections/cart/records/{id_bucket}")
    suspend fun patchCart(@Path("id_bucket") id_bucket: String, @Body request: RequestCart): ResponseCart

    @POST("collections/orders/records")
    suspend fun postOrder(@Body request: RequestOrder): ResponseOrder

    @GET("collections/orders/records")
    suspend fun getOrders(): ResponsesOrders

    @POST("collections/users/request-otp")
    suspend fun postOTPReq(@Body request: OTPReq): OTPReqResponse

    @POST("collections/users/auth-with-otp")
    suspend fun postOTPRes(@Body request: OTPRes): OTPResResponse






}