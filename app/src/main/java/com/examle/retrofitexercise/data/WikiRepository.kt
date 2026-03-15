package com.examle.retrofitexercise.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WikiRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://fi.wikipedia.org/w/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: WikiService by lazy {
        retrofit.create(WikiService::class.java)
    }

    suspend fun hitCountCheck(name: String): WikiResponse {
        return service.getWikiHits(name = name)
    }
}