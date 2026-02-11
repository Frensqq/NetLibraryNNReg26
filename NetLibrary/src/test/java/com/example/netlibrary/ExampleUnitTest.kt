package com.example.netlibrary

import com.example.netlibrary.data.remoute.PBApi
import com.example.netlibrary.domain.model.RequestAuth
import com.example.netlibrary.domain.model.RequestCart
import com.example.netlibrary.domain.model.RequestOrder
import com.example.netlibrary.domain.model.RequestRegister
import com.example.netlibrary.domain.model.RequestUser
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import org.junit.Test

import org.junit.Assert.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {

    val retrofit = Retrofit.Builder()
        .baseUrl("http://127.0.0.1:8090/api/")
        .addConverterFactory(GsonConverterFactory.create())
        .client(OkHttpClient.Builder().build())
        .build()

    val api = retrofit.create(PBApi::class.java)

    val email = "email${System.currentTimeMillis()}@test.ru"

     fun registration(email: String)
        = runBlocking {
            api.register(RequestRegister(
                email,
                "11111111",
                "11111111"
            )).id
        }

    val userId = registration(email)
    val productId =getProductsId()
    val cartId = CartId()
    fun getProductsId()
    = runBlocking {
        api.getProducts().items[0].id
    }

    @Test
    fun getInfProfile(){
        runBlocking {
            api.getUser(
                userId
            )
        }
    }
    @Test
    fun redactProfile(){
        runBlocking {
            api.patchUser(
                userId,
                RequestUser(
                    email,
                    true,
                    "test",
                    "test",
                    "test",
                    "17-03-2007",
                    "test",
                )
            )
        }
    }

    fun CartId() = runBlocking {
        api.postCart(RequestCart(
            userId,
            productId,
            1
        ))
    }.id

    @Test
    fun registration(){
        registration("email1${System.currentTimeMillis()}@test.ru")
    }

    @Test
    fun auth(){ runBlocking {
        runBlocking {
            api.authorization(RequestAuth(
                email,
                "11111111"
            ))
        }

    }}

    @Test
    fun getNews(){ runBlocking {
        api.getNews()
    }}

    @Test
    fun getOrders(){ runBlocking {
        api.getOrders()
    }}

    @Test
    fun addCart(){
        cartId
    }

    @Test
    fun createOrder(){
        runBlocking {
            api.postOrder(
                RequestOrder(
                    userId,
                    productId,
                    1
                )
            )
        }
    }



    @Test
    fun redactCart(){ runBlocking {
        api.patchCart(
            cartId,
            RequestCart(
            userId,
            productId,
            2
        ))
    }}


    @Test
    fun getProducts(){ runBlocking {
        api.getProducts()
    }}


    @Test
    fun getProductsDescription(){ runBlocking {
        val product = api.getProducts()
        api.getProduct(product.items[0].id)
    }}

    @Test
    fun search(){ runBlocking {
        api.getProducts("title ~ 'nike'")
    }}






}