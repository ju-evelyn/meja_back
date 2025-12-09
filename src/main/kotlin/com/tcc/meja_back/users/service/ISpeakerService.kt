package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.SpeakerDTO

interface ISpeakerService {
    fun saveSpeaker(speakerDTO: SpeakerDTO): SpeakerDTO
    fun getSpeaker(speakerDTO: SpeakerDTO): SpeakerDTO?
    fun getAllSpeakers(): List<SpeakerDTO>
    fun deleteSpeakerById(speakerDTO: SpeakerDTO)
    fun deleteSpeakerByUserId(userId: String)
}
