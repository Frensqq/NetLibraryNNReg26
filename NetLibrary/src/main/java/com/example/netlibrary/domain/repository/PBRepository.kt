package com.example.netlibrary.domain.repository

import com.example.netlibrary.domain.model.NetworkResults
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
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PBRepository {
    suspend fun register(request: RequestRegister): NetworkResults<ResponseRegister>

    suspend fun getUser( id_user: String): NetworkResults<User>

    suspend fun patchUser(id_user: String, request: RequestUser): NetworkResults<User>

    suspend fun authorization( request: RequestAuth): NetworkResults<ResponseAuth>

    suspend fun getToken(): NetworkResults<UsersAuth>

    suspend fun deleteUser( id_token: String): NetworkResults<Unit>

    suspend fun getNews(): NetworkResults<ResponsesNews>

    suspend fun getProducts(filter: String? = null): NetworkResults<ResponsesProduct>

    suspend fun getProduct(id_product: String): NetworkResults<Product>

    suspend fun getProject(): NetworkResults<ResponsesProject>


    suspend fun postProject( request: RequestProject): NetworkResults<Project>

    suspend fun postCart( request: RequestCart): NetworkResults<ResponseCart>


    suspend fun patchCart( id_bucket: String,  request: RequestCart):  NetworkResults<ResponseCart>

    suspend fun postOrder( request: RequestOrder): NetworkResults<ResponseOrder>


    suspend fun getOrders(): NetworkResults<ResponsesOrders>

    suspend fun postOTPReq( request: OTPReq): NetworkResults<OTPReqResponse>

    suspend fun postOTPRes( request: OTPRes): NetworkResults<OTPResResponse>
}

