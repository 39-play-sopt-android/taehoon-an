package org.sopt.play.core.exception

class MissingAuthCodeException(
    message: String = "인증 코드가 존재하지 않습니다.",
) : Exception(message)
