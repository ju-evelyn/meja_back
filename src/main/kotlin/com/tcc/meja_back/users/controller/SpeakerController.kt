package com.tcc.meja_back.users.controller

import com.tcc.meja_back.users.dto.request.SpeakerDTO
import com.tcc.meja_back.users.service.ISpeakerService
import com.tcc.meja_back.users.service.UserSpeakerService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/speakers")
class SpeakerController(
    private val speakerService: ISpeakerService,
    private val userSpeakerService: UserSpeakerService,
) {

    @PostMapping
    fun saveSpeaker(@RequestBody speakerDTO: SpeakerDTO): ResponseEntity<SpeakerDTO> {
        return try {
            val speaker = userSpeakerService.saveSpeakerAndUpdateUser(speakerDTO)
            ResponseEntity.status(HttpStatus.CREATED).body(speaker)
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }

    @GetMapping("/get")
    fun getSpeaker(@RequestBody speakerDTO: SpeakerDTO): ResponseEntity<SpeakerDTO?> {
        val speaker = speakerService.getSpeaker(speakerDTO)
        return if (speaker != null) {
            ResponseEntity.ok(speaker)
        } else return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null)
    }

    @GetMapping("/all")
    fun getAllSpeakers(): ResponseEntity<List<SpeakerDTO>> {
        val speakers = speakerService.getAllSpeakers()
        return ResponseEntity.ok(speakers)
    }

    @DeleteMapping("/delete")
    fun deleteSpeaker(@RequestBody speakerDTO: SpeakerDTO): ResponseEntity<Unit> {
        return try {
            userSpeakerService.deleteSpeakerAndUpdateUser(speakerDTO)
            return ResponseEntity.ok().build()
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }
}
