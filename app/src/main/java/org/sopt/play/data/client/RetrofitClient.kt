package org.sopt.play.data.client

import android.util.Log
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.sopt.play.BuildConfig
import org.sopt.play.core.local.login.AuthManager
import org.sopt.play.data.client.interceptor.AuthInterceptor
import org.sopt.play.data.service.LoginService
import org.sopt.play.data.service.SearchService
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class RetrofitClient(
    authManager: AuthManager
    ) {
    private val baseUrl = BuildConfig.BASE_URL
    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val loggingInterceptor = HttpLoggingInterceptor { message ->
        Log.d("ApiLog", message)
    }.apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }

        redactHeader("Authorization")
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(authManager))
        .addInterceptor { chain ->
            if (
                chain.request().url.encodedPath
                    .endsWith("/members/authorization-code")
            ) {
                chain.proceed(chain.request())
            } else {
                loggingInterceptor.intercept(chain)
            }
        }
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(
                json.asConverterFactory(
                    "application/json".toMediaType(),
                ),
            )
            .build()
    }

    val searchService: SearchService by lazy {
        retrofit.create(SearchService::class.java)
    }

    val loginService: LoginService by lazy{
        retrofit.create(LoginService::class.java)
    }
}
