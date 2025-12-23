package eu.pkgsoftware.babybuddywidgets.wear.networking

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.jackson.JacksonConverterFactory
import java.util.concurrent.TimeUnit
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.databind.util.StdDateFormat
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper

class BabyBuddyClient(
    private var serverUrl: String,
    private var token: String
) {
    private val authInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Token $token")
            .build()
        chain.proceed(request)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val mapper = jacksonObjectMapper().apply {
        disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
        dateFormat = StdDateFormat().withColonInTimeZone(true)
    }

    private var retrofit: Retrofit? = null
    private var service: BabyBuddyApiService? = null

    init {
        rebuild()
    }

    fun updateConfig(newUrl: String, newToken: String) {
        if (serverUrl != newUrl || token != newToken) {
            serverUrl = newUrl
            token = newToken
            rebuild()
        }
    }

    private fun rebuild() {
        if (serverUrl.isBlank()) return

        val baseUrl = if (serverUrl.endsWith("/")) serverUrl else "$serverUrl/"

        retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(JacksonConverterFactory.create(mapper))
            .build()

        service = retrofit!!.create(BabyBuddyApiService::class.java)
    }

    fun getService(): BabyBuddyApiService? = service
}
