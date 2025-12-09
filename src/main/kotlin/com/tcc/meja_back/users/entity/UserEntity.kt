package com.tcc.meja_back.users.entity

import com.google.cloud.firestore.annotation.DocumentId
import com.tcc.meja_back.users.entity.enums.UserRole
import java.time.Instant

data class UserEntity(
    @DocumentId
    val userId: String? = null,
    val name: String? = null,
    val email: String? = null,
    val birthDate: Instant? = null,
    var userRole: UserRole? = null,
    val phone: String? = null,
    val cpfRg: String? = null,
    val synchronizedWithGAuth: Boolean? = false,
    val creationDate: Instant? = null,
    var updateDate: Instant? = null,
    val token: String? = null,
)