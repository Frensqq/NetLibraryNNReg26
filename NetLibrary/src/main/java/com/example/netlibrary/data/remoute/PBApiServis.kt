package com.example.netlibrary.data.remoute

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object PBApiServis {

    private val BASEURL = ""

    val instance: PBApi by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASEURL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(PBApi::class.java)
    }

    fun getImageUrl(collection: String, record: String, id: String): String{
        return "${BASEURL}file/$collection/$record/$id"
    }
}