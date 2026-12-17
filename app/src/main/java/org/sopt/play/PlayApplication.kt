package org.sopt.play

import android.app.Application
import org.sopt.play.core.local.login.AuthManager
import org.sopt.play.data.client.RetrofitClient
import org.sopt.play.data.datasource.login.LoginDataSource
import org.sopt.play.data.datasource.post.PostDataSource
import org.sopt.play.data.repository.login.LoginRepository
import org.sopt.play.data.repository.login.LoginRepositoryImpl
import org.sopt.play.data.repository.post.PostRepository
import org.sopt.play.data.repository.post.PostRepositoryImpl

class PlayApplication : Application() {
    val authManager: AuthManager by lazy {
        AuthManager(applicationContext)
    }

    private val loginDataSource by lazy {
        LoginDataSource(
            service = RetrofitClient.loginService
        )
    }

    private val postDataSource by lazy {
        PostDataSource(
            service = RetrofitClient.searchService
        )
    }

    val loginRepository: LoginRepository by lazy {
        LoginRepositoryImpl(
            dataSource = loginDataSource
        )
    }

    val postRepository: PostRepository by lazy {
        PostRepositoryImpl(
            dataSource = postDataSource,
            authManager = authManager
        )
    }
}
