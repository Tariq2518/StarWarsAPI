package com.financemanager.swapitask.data.repo

import com.financemanager.swapitask.data.models.Planet
import com.financemanager.swapitask.data.remote.SwapiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.financemanager.swapitask.data.remote.Result

class PlanetRepository(private val apiService: SwapiService) {
    
    suspend fun getAllPlanets(): Result<List<Planet>> = withContext(Dispatchers.IO) {
        try {
            val allPlanets = mutableListOf<Planet>()
            var currentPage = 1
            var hasNextPage = true
            
            while (hasNextPage) {
                val response = apiService.getPlanets(currentPage)
                allPlanets.addAll(response.results)
                hasNextPage = response.next != null
                currentPage++
            }
            
            Result.Success(allPlanets)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}