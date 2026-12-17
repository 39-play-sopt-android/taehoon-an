package org.sopt.play.data.model.post

data class PostPage(
    val posts: List<Post>,
    val nextCursor: Long?,
    val hasNext: Boolean,
)
