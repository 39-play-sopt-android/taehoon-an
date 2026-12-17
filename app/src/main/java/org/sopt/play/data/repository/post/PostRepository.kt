package org.sopt.play.data.repository.post

import org.sopt.play.data.dto.post.request.PostCreateRequest
import org.sopt.play.data.dto.post.request.PostEditRequest
import org.sopt.play.data.model.post.Post
import org.sopt.play.data.model.post.PostPage

interface PostRepository {
    suspend fun getPosts(
        keyword: String?,
        cursor: Long?,
        size: Int?,
    ): PostPage

    suspend fun createPost(
        request: PostCreateRequest
    ) : Post

    suspend fun editPost(
        postId: Long,
        request: PostEditRequest,
    ): Post

    suspend fun deletePost(
        postId: Long,
    )
}
