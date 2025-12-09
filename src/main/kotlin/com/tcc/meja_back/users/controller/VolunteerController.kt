package com.tcc.meja_back.users.controller

import com.tcc.meja_back.users.dto.request.VolunteerRequestDTO
import com.tcc.meja_back.users.dto.response.VolunteerResponseDTO
import com.tcc.meja_back.users.service.IUserVolunteerService
import com.tcc.meja_back.users.service.IVolunteerService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/volunteers")
class VolunteerController(
    private val volunteerService: IVolunteerService,
    private val userVolunteerService: IUserVolunteerService,
) {

    @PostMapping
    fun saveVolunteer(@RequestBody volunteerRequestDTO: VolunteerRequestDTO): ResponseEntity<VolunteerResponseDTO> {
        val volunteer = userVolunteerService.registerVolunteerAndUpdateUser(volunteerRequestDTO)
        return ResponseEntity.status(HttpStatus.CREATED).body(volunteer)
    }

    @PostMapping("/get")
    fun getVolunteer(@RequestBody volunteerRequestDTO: VolunteerRequestDTO): ResponseEntity<VolunteerResponseDTO> {
        val volunteer = volunteerService.getVolunteer(volunteerRequestDTO)
        return ResponseEntity.ok(volunteer)
    }

    @GetMapping("/all")
    fun getAllVolunteers(): ResponseEntity<List<VolunteerResponseDTO>> {
        val volunteers = volunteerService.getAllVolunteers()
        return ResponseEntity.ok(volunteers)
    }

    @DeleteMapping("/delete")
    fun deleteVolunteer(@RequestBody volunteerRequestDTO: VolunteerRequestDTO): ResponseEntity<Unit> {
        userVolunteerService.deleteVolunteerAndUpdateUser(volunteerRequestDTO)
        return ResponseEntity.ok().build()
    }
}
