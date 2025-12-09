package com.tcc.meja_back.lectures

import java.time.LocalDate

data class LectureDTO(
    val lectureId: String?,
    var speakerId: String?,
    var name: String?,
    var date: LocalDate?,
    var ratingAverage: Double?,
    var qrCode: String?,
)
