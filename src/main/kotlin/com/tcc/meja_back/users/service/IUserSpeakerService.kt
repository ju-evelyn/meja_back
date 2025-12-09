package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.SpeakerDTO

interface IUserSpeakerService {
    fun saveSpeakerAndUpdateUser(speakerDTO: SpeakerDTO): SpeakerDTO
    fun deleteSpeakerAndUpdateUser(speakerDTO: SpeakerDTO)
}