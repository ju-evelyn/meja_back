package com.tcc.meja_back.users.entity

import com.google.cloud.firestore.annotation.DocumentId
import com.tcc.meja_back.users.entity.enums.VolunteerCommittee
import com.tcc.meja_back.users.entity.enums.VolunteerRole
import java.time.Instant

data class VolunteerEntity(
    @DocumentId
    val volunteerId: String? = null,
    val userId: String? = null,
    val name: String? = null,
    val role: VolunteerRole? = null,
    val committee: VolunteerCommittee? = null,
    val creationDate: Instant? = null,
    val updateDate: Instant? = null,
)
