package com.tcc.meja_back.lectures

import com.tcc.meja_back.exceptions.ResourceNotFoundException
import java.time.LocalDate
import java.time.ZoneId
import java.util.Date
import org.springframework.stereotype.Service

@Service
class LectureService(
    private val lectureRepository: LectureRepository,
    private val lectureConverter: LectureConverter,
) : ILectureCreationService, ILectureQueryService, ILectureDeletionService {

    override fun saveLecture(lectureDTO: LectureDTO): LectureDTO {
        val lectureEntity = lectureDTO.lectureId?.let { lectureRepository.findLectureById(it) }
        val editedEntity = lectureConverter.lectureDtoToEntity(lectureDTO = lectureDTO, lectureEntity = lectureEntity)
        lectureRepository.saveLecture(editedEntity)
        return lectureConverter.lectureEntityToDto(editedEntity)
    }

    override fun getLecture(lectureDTO: LectureDTO): LectureDTO? {
        val lectureEntity = lectureDTO.lectureId?.let { lectureRepository.findLectureById(lectureDTO.lectureId) }
            ?: lectureDTO.name?.let { lectureRepository.findLectureByName(lectureDTO.name!!) }
            ?: throw ResourceNotFoundException("Lecture not found for ID: ${lectureDTO.lectureId}")
        return lectureEntity.let { lectureConverter.lectureEntityToDto(lectureEntity) }
    }

    override fun getLecturesBySpeakerId(lectureDTO: LectureDTO): List<LectureDTO> {
        val lectureEntities = lectureDTO.speakerId?.let { lectureRepository.findBySpeakerId(it) }
            ?: throw ResourceNotFoundException("Lecture not found for speaker")
        return lectureEntities.map { lectureConverter.lectureEntityToDto(it) }
    }

    override fun getUpcomingLectures(): List<LectureDTO> {
        val lectureEntities = lectureRepository.findByDateGreaterThanEqual(LocalDate.now())
        return lectureEntities.map { lectureConverter.lectureEntityToDto(it) }
    }

    override fun getAllLectures(): List<LectureDTO> {
        val lectureEntities = lectureRepository.findAllLectures()
        return lectureEntities.map { lectureConverter.lectureEntityToDto(it) }
    }

    override fun getLecturesCountBetweenDates(startDate: LocalDate, endDate: LocalDate): Int {
        val start = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant())
        val end = Date.from(endDate.atStartOfDay(ZoneId.systemDefault()).toInstant())

        return lectureRepository.countLecturesBetweenDates(start, end)
    }

    override fun deleteLecture(lectureDTO: LectureDTO) {
        lectureDTO.lectureId?.let {
            lectureRepository.findLectureById(it)
            lectureRepository.deleteLectureById(it)
        }
    }
}
