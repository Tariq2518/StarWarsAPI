package com.financemanager.swapitask.data.models

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Planet(
    @SerializedName("name")
    val name: String,
    
    @SerializedName("climate")
    val climate: String,
    
    @SerializedName("orbital_period")
    val orbitalPeriod: String,
    
    @SerializedName("gravity")
    val gravity: String,
    
    @SerializedName("url")
    val url: String
) : Parcelable {
    // Extract planet ID from URL for image generation
    fun getPlanetId(): Int {
        return url.split("/").lastOrNull { it.isNotEmpty() }?.toIntOrNull() ?: 1
    }
    
    // Generate Picsum image URL
    fun getImageUrl(width: Int = 400, height: Int = 300): String {
        val seed = getPlanetId()
        return "https://picsum.photos/seed/$seed/$width/$height"
    }

}
