package org.sopt.play.core.exception

class InvalidResponseException(
    message: String = "서버 응답이 올바르지 않습니다.",
) : Exception(message)
