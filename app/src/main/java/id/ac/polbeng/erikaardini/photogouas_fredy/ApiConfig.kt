package id.ac.polbeng.erikaardini.photogouas_fredy

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class PhotographerResponse(
    val status: String? = null,
    val data: List<PhotographerItem>? = null
)

data class PhotographerItem(
    val id: Int? = null,
    val name: String? = null,
    val specialty: String? = null,
    val city: String? = null,
    val rating: Double? = null
)

interface ApiService {
    @GET("api/photographers")
    fun getPhotographers(): Call<PhotographerResponse>
}

object ApiConfig {
    const val BASE_URL = "http://10.18.45.237:8000/"

    fun getApiService(): ApiService {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}