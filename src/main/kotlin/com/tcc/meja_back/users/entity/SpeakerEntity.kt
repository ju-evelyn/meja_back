package com.tcc.meja_back.users.entity

import com.google.cloud.firestore.annotation.DocumentId
import java.time.Instant

data class SpeakerEntity(
    @DocumentId
    val speakerId: String? = null,
    val userId: String? = null,
    val name: String? = null,
    val interests: List<String>? = null,
    val creationDate: Instant? = null,
    val updateDate: Instant? = null,
)
