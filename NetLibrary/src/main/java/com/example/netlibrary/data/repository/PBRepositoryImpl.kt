package com.example.netlibrary.data.repository

import android.content.Context

import com.example.netlibrary.data.remoute.PBApi
import com.example.netlibrary.domain.model.Error400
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
import com.example.netlibrary.domain.repository.PBRepository
import com.example.netlibrary.network.NetworkMonitor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException
import java.io.File
import java.io.IOException

class PBRepositoryImpl(private val api: PBApi, private val context: Context, private val networkMonitor: NetworkMonitor): PBRepository {

    private suspend fun<T> safeApiCall( apiCall: suspend () -> T): NetworkResults<T>  {

        if(!networkMonitor.IsConnected()){
            return NetworkResults.NoInternet
        }
        return try {
            NetworkResults.Success(apiCall())
        }catch (e: IOException){
            NetworkResults.NoInternet
        }catch( e: HttpException){
            NetworkResults.Error(
                Error400(
                    e.code(),
                    e.message()?: "HttpError",
                    mapOf("raw" to (e.response()?.errorBody()?.string()).toString())
                )
            )
        }catch (e: Exception){
            NetworkResults.Error(
                Error400(
                    -1,
                    e.message?: "UnknownError"
                )
            )
        }
    }

    override suspend fun authorization(request: RequestAuth): NetworkResults<ResponseAuth> =safeApiCall{
        api.authorization(request)
    }

    override suspend fun deleteUser(id_token: String): NetworkResults<Unit> =safeApiCall{
        api.deleteUser(id_token)
    }

    override suspend fun getNews(): NetworkResults<ResponsesNews> =safeApiCall{
        api.getNews()
    }

    override suspend fun getProduct(id_product: String): NetworkResults<Product> =safeApiCall{
        api.getProduct(id_product)
    }

    override suspend fun getProducts(filter: String?): NetworkResults<ResponsesProduct> =safeApiCall{
        api.getProducts()
    }

    override suspend fun getProject(): NetworkResults<ResponsesProject> =safeApiCall{
        api.getProject()
    }

    override suspend fun getToken(): NetworkResults<UsersAuth> =safeApiCall{
        api.getToken()
    }

    override suspend fun patchCart(
        id_bucket: String,
        request: RequestCart
    ): NetworkResults<ResponseCart> =safeApiCall{
        api.patchCart(id_bucket,request)
    }

    override suspend fun getUser(id_user: String): NetworkResults<User> =safeApiCall{
        api.getUser(id_user)
    }

    override suspend fun patchUser(id_user: String, request: RequestUser): NetworkResults<User> =safeApiCall{
        api.patchUser(id_user,request)
    }

    override suspend fun postCart(request: RequestCart): NetworkResults<ResponseCart> =safeApiCall{
        api.postCart(request)
    }

    override suspend fun postOrder(request: RequestOrder): NetworkResults<ResponseOrder> =safeApiCall{
        api.postOrder(request)
    }

    override suspend fun postProject(request: RequestProject): NetworkResults<Project> =safeApiCall{

        val fields = mutableMapOf<String, RequestBody>().apply {
            this["category"] = request.category.toRequestBody("text/plain".toMediaType())
            this["title"] = request.title.toRequestBody("text/plain".toMediaType())
            this["dateStart"] = request.dateStart.toRequestBody("text/plain".toMediaType())
            this["dateEnd"] = request.dateEnd.toRequestBody("text/plain".toMediaType())
            this["typeProject"] = request.typeProject.toRequestBody("text/plain".toMediaType())
            this["user_id"] = request.user_id.toRequestBody("text/plain".toMediaType())
            this["description_source"] = request.description_source.toRequestBody("text/plain".toMediaType())
            this["gender"] = request.gender.toRequestBody("text/plain".toMediaType())

        }

        val imagePart = request.image?.let { uri ->
            val file = File.createTempFile("image_",".jpg", context.cacheDir)
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                file.outputStream().use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            val requestBody = file.asRequestBody("image/*".toMediaType())
            MultipartBody.Part?.createFormData("image", file.name, requestBody)
        }

        api.postProject(fields, imagePart)
    }

    override suspend fun register(request: RequestRegister): NetworkResults<ResponseRegister> =safeApiCall{
        api.register(request)
    }

    override suspend fun getOrders(): NetworkResults<ResponsesOrders> =safeApiCall{
        api.getOrders()
    }

    override suspend fun postOTPReq(request: OTPReq): NetworkResults<OTPReqResponse> =safeApiCall{
        api.postOTPReq(request)
    }

    override suspend fun postOTPRes(request: OTPRes): NetworkResults<OTPResResponse> =safeApiCall{
        api.postOTPRes(request)
    }

}