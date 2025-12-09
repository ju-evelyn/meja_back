package com.tcc.meja_back.users.service

import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO
import com.tcc.meja_back.users.entity.enums.UserRole
import org.springframework.stereotype.Service

@Service
class UserVolunteerService(
    private val volunteerService: IVolunteerService,
    private val userService: IUserRoleService
): IUserVolunteerService {
    override fun registerVolunteerAndUpdateUser(volunteerDTO: VolunteerRequestDTO): VolunteerResponseDTO {
        val savedVolunteer = volunteerService.saveVolunteer(volunteerDTO)
        volunteerDTO.userId?.let {
            userService.updateUserRole(it, UserRole.VOLUNTEER)
        }
        return savedVolunteer
    }

    override fun deleteVolunteerAndUpdateUser(volunteerDTO: VolunteerRequestDTO) {
        volunteerService.deleteVolunteerById(volunteerDTO)
        userService.updateUserRole(volunteerDTO.userId!!, UserRole.VISITOR)
    }
}