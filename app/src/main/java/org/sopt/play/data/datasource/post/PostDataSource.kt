package org.sopt.play.data.datasource.post

import org.sopt.play.data.dto.BaseResponse
import org.sopt.play.data.dto.post.request.PostCreateRequest
import org.sopt.play.data.dto.post.request.PostEditRequest
import org.sopt.play.data.dto.post.response.PostResponse
import org.sopt.play.data.dto.post.response.PostSliceResponse
import org.sopt.play.data.service.SearchService

class PostDataSource(
    private val service: SearchService,
) {
    suspend fun getPosts(
        keyword: String?,
        cursor: Long?,
        size: Int?,
    ): BaseResponse<PostSliceResponse> {
        return service.getPosts(
            keyword = keyword,
            cursor = cursor,
            size = size,
        )
    }

    suspend fun createPost(
        request: PostCreateRequest,
    ): BaseResponse<PostResponse> {
        return service.createPost(
            request = request,
        )
    }

    suspend fun editPost(
        postId: Long,
        request: PostEditRequest,
    ): BaseResponse<PostResponse> {
        return service.editPost(
            postId = postId,
            request = request,
        )
    }

    suspend fun deletePost(
        postId: Long,
    ): BaseResponse<String> {
        return service.deletePost(
            postId = postId,
        )
    }
}
