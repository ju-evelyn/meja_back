package com.tcc.meja_back.lectures

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/lectures")
class LectureController(
    private val lectureCreationService: ILectureCreationService,
    private val lectureQueryService: ILectureQueryService,
    private val lectureDeletionService: ILectureDeletionService,
    private val notificationService: NotificationService
) {
    @PostMapping
    fun saveLecture(@RequestBody lectureDTO: LectureDTO): ResponseEntity<LectureDTO> {
        return try {
            val lecture = lectureCreationService.saveLecture(lectureDTO)
            return ResponseEntity.status(HttpStatus.CREATED).body(lecture)
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()
        }
    }

    @PostMapping("/get")
    fun getLecture(@RequestBody lectureDTO: LectureDTO): ResponseEntity<LectureDTO> {
        val lecture = lectureQueryService.getLecture(lectureDTO)
        return ResponseEntity.ok(lecture)
    }

    @PostMapping("/by-speaker")
    fun getLecturesBySpeakerId(@RequestBody lectureDTO: LectureDTO): ResponseEntity<List<LectureDTO>> {
        val lectures = lectureQueryService.getLecturesBySpeakerId(lectureDTO)
        return ResponseEntity.ok(lectures)
    }

    @PostMapping("/upcoming")
    fun getUpcomingLectures(): ResponseEntity<List<LectureDTO>> {
        val lectures = lectureQueryService.getUpcomingLectures()
        return ResponseEntity.ok(lectures)
    }

    @PostMapping("/all")
    fun getAllLectures(): ResponseEntity<List<LectureDTO>> {
        val lectures = lectureQueryService.getAllLectures()
        return ResponseEntity.ok(lectures)
    }

    @PostMapping("/delete")
    fun deleteLecture(@RequestBody lectureDTO: LectureDTO): ResponseEntity<Unit> {
        lectureDeletionService.deleteLecture(lectureDTO)
        return ResponseEntity.ok().build()
    }

    @PostMapping("/notify-upcoming-lectures")
    fun notifyLectures(): ResponseEntity<String> {
        return try {
            notificationService.scheduleNotificationsForUpcomingLectures()
            ResponseEntity.ok("Notifications scheduled successfully.")
        } catch (e: Exception) {
            println("Error scheduling notifications: ${e.message}")
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to schedule notifications.")
        }
    }
}
