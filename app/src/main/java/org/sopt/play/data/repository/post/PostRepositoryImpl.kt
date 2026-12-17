package org.sopt.play.data.repository.post

import org.sopt.play.core.exception.InvalidResponseException
import org.sopt.play.data.datasource.post.PostDataSource
import org.sopt.play.data.dto.post.request.PostCreateRequest
import org.sopt.play.data.dto.post.request.PostEditRequest
import org.sopt.play.data.mapper.post.toModel
import org.sopt.play.data.model.post.Post
import org.sopt.play.data.model.post.PostPage

class PostRepositoryImpl(
    private val dataSource: PostDataSource,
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
    ): Post =
        dataSource.createPost(
            request = request,
        ).data?.toModel()
            ?: throw InvalidResponseException("게시글 생성 응답에 data가 없습니다.")

    override suspend fun editPost(
        postId: Long,
        request: PostEditRequest,
    ): Post =
        dataSource.editPost(
            postId = postId,
            request = request,
        ).data?.toModel()
            ?: throw InvalidResponseException("게시글 수정 응답에 data가 없습니다.")

    override suspend fun deletePost(
        postId: Long,
    ) {
        dataSource.deletePost(
            postId = postId,
        )
    }
}
