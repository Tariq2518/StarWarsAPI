package com.financemanager.swapitask.data.models

import com.google.gson.annotations.SerializedName

data class PlanetsResponse(
    @SerializedName("results")
    val results: List<Planet>,
    
    @SerializedName("next")
    val next: String?,
    
    @SerializedName("previous")
    val previous: String?
)