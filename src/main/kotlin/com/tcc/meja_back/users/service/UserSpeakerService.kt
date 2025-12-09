package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.entity.enums.UserRole
import org.springframework.stereotype.Service

@Service
class UserSpeakerService(
    private val speakerService: ISpeakerService,
    private val userService: IUserRoleService
) : IUserSpeakerService {
    override fun saveSpeakerAndUpdateUser(speakerDTO: SpeakerDTO): SpeakerDTO {
        val savedSpeaker = speakerService.saveSpeaker(speakerDTO)
        speakerDTO.userId.let {
            userService.updateUserRole(it, UserRole.SPEAKER)
        }
        return savedSpeaker
    }

    override fun deleteSpeakerAndUpdateUser(speakerDTO: SpeakerDTO) {
        speakerService.deleteSpeakerById(speakerDTO)
        userService.updateUserRole(speakerDTO.userId, UserRole.SPEAKER)
    }
}