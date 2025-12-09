package com.tcc.meja_back.users.dto.request

import com.tcc.meja_back.users.entity.enums.VolunteerCommittee
import com.tcc.meja_back.users.entity.enums.VolunteerRole

data class VolunteerRequestDTO(
    val volunteerId: String?,
    val userId: String?,
    val name: String?,
    val role: VolunteerRole?,
    val committee: VolunteerCommittee?,
)
