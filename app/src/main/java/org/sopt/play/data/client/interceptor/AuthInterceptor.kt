package org.sopt.play.data.client.interceptor

import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import org.sopt.play.core.exception.MissingAuthCodeException
import org.sopt.play.core.local.login.AuthManager

class AuthInterceptor(
    private val authManager: AuthManager,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()

        if (request.header("Requires-Auth") != "true") {
            return chain.proceed(request)
        }

        val authorizationCode = runBlocking {
            authManager.getAuthorizationCode()
        }?.takeIf { it.isNotBlank() }
            ?: throw MissingAuthCodeException()

        val newRequest = request.newBuilder()
            .removeHeader("Requires-Auth")
            .header("Authorization", authorizationCode)
            .build()

        return chain.proceed(newRequest)
    }
}
