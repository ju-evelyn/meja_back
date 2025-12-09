package com.tcc.meja_back.lectures

import com.google.cloud.firestore.annotation.DocumentId
import java.time.Instant

data class LectureEntity(
    @DocumentId
    val lectureId: String? = null,
    var speakerId: String? = null,
    var name: String? = null,
    var date: Instant? = null,
    var ratingAverage: Double? = null,
    var qrCode: String? = null,
    val creationDate: Instant? = null,
    var updateDate: Instant? = null,
)
