package com.tcc.meja_back.users.entity

import com.google.cloud.firestore.annotation.DocumentId

data class InterestEntity(
    @DocumentId
    val id: String? = null,
    val name: String? = null,
)
