package org.sopt.play.core.exception

import java.io.IOException

class MissingAuthCodeException(
    message: String = "인증 코드가 존재하지 않습니다.",
) : IOException(message)
