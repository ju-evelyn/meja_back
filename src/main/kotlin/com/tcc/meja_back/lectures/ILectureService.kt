package com.tcc.meja_back.lectures

import java.time.LocalDate

interface ILectureCreationService {
    fun saveLecture(lectureDTO: LectureDTO): LectureDTO
}

interface ILectureQueryService {
    fun getLecture(lectureDTO: LectureDTO): LectureDTO?
    fun getLecturesBySpeakerId(lectureDTO: LectureDTO): List<LectureDTO>
    fun getUpcomingLectures(): List<LectureDTO>
    fun getAllLectures(): List<LectureDTO>
    fun getLecturesCountBetweenDates(startDate: LocalDate, endDate: LocalDate): Int
}

interface ILectureDeletionService {
    fun deleteLecture(lectureDTO: LectureDTO)
}
