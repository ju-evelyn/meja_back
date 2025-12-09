package com.tcc.meja_back.users.dto.request

data class SpeakerDTO(
    val speakerId: String?,
    val userId: String,
    val name: String?,
    val interests: List<String>?,
)
