package dev.rakamin.newsapp.network

import dev.rakamin.newsapp.model.NewsResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsInterface {

    // Fungsi untuk mengambil Headline
    @GET("v2/top-headlines")
    fun getHeadlines(
        @Query("country") country: String = "us",
        @Query("apiKey") apiKey: String = ApiConfig.API_KEY
    ): Call<NewsResponse>

    // Fungsi untuk mengambil Semua Berita (untuk Infinite Scroll)
    @GET("v2/everything")
    fun getEverything(
        @Query("q") query: String = "indonesia",
        @Query("page") page: Int,
        @Query("apiKey") apiKey: String = ApiConfig.API_KEY
    ): Call<NewsResponse>
}

object ApiConfig {
    const val API_KEY = "b2a0682c77e64bd9be1f9d048f82505e"
}