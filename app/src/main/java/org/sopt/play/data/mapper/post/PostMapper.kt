package org.sopt.play.data.mapper.post

import org.sopt.play.data.dto.post.response.PostResponse
import org.sopt.play.data.dto.post.response.PostSliceResponse
import org.sopt.play.data.model.post.Post
import org.sopt.play.data.model.post.PostPage

fun PostResponse.toModel(): Post {
    return Post(
        id = id,
        title = title,
        content = content,
        author = author,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
}

fun PostSliceResponse.toModel(): PostPage {
    return PostPage(
        posts = posts.map { it.toModel() },
        nextCursor = nextCursor,
        hasNext = hasNext,
    )
}
