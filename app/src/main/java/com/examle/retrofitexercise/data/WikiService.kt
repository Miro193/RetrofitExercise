package com.examle.retrofitexercise.data

import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface WikiService {
    @Headers("User-Agent: PresidentApp/1.0")
    @GET("api.php")
    suspend fun getWikiHits(
        @Query("action") action: String = "query",
        @Query("format") format: String = "json",
        @Query("list") list: String = "search",
        @Query("srsearch") name: String
    ): WikiResponse
}