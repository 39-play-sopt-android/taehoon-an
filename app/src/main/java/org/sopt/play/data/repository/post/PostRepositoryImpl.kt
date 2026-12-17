package org.sopt.play.data.repository.post

import org.sopt.play.core.exception.InvalidResponseException
import org.sopt.play.core.exception.MissingAuthCodeException
import org.sopt.play.core.local.login.AuthManager
import org.sopt.play.data.datasource.post.PostDataSource
import org.sopt.play.data.dto.post.request.PostCreateRequest
import org.sopt.play.data.dto.post.request.PostEditRequest
import org.sopt.play.data.mapper.post.toModel
import org.sopt.play.data.model.post.Post
import org.sopt.play.data.model.post.PostPage

class PostRepositoryImpl(
    private val dataSource: PostDataSource,
    private val authManager: AuthManager,
) : PostRepository {

    override suspend fun getPosts(
        keyword: String?,
        cursor: Long?,
        size: Int?,
    ): PostPage =
        dataSource.getPosts(
            keyword = keyword,
            cursor = cursor,
            size = size,
        ).data?.toModel()
            ?: throw InvalidResponseException("게시글 조회 응답에 data가 없습니다.")

    override suspend fun createPost(
        request: PostCreateRequest,
    ): Post {
        val authorizationCode = authManager.getAuthorizationCode()
            ?: throw MissingAuthCodeException()

        return dataSource.createPost(
            authorizationCode = authorizationCode,
            request = request,
        ).data?.toModel()
            ?: throw InvalidResponseException("게시글 생성 응답에 data가 없습니다.")
    }

    override suspend fun editPost(
        postId: Long,
        request: PostEditRequest,
    ): Post {
        val authorizationCode = authManager.getAuthorizationCode()
            ?: throw MissingAuthCodeException()

        return dataSource.editPost(
            authorizationCode = authorizationCode,
            postId = postId,
            request = request,
        ).data?.toModel()
            ?: throw InvalidResponseException("게시글 수정 응답에 data가 없습니다.")
    }

    override suspend fun deletePost(
        postId: Long,
    ) {
        val authorizationCode = authManager.getAuthorizationCode()
            ?: throw MissingAuthCodeException()

        dataSource.deletePost(
            authorizationCode = authorizationCode,
            postId = postId,
        )
    }
}
