package com.financemanager.swapitask.data.remote

import com.financemanager.swapitask.data.models.PlanetsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SwapiService {
    @GET("planets/")
    suspend fun getPlanets(
        @Query("page") page: Int = 1
    ): PlanetsResponse
    
    companion object {
        const val BASE_URL = "https://swapi.dev/api/"
    }
}