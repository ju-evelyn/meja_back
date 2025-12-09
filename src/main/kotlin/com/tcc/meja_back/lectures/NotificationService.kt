package com.tcc.meja_back.lectures

import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import com.tcc.meja_back.users.service.UserService
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import org.springframework.stereotype.Service

@Service
class NotificationService(
    private val lectureService: ILectureQueryService,
    private val userService: UserService
) {
    fun sendNotificationToUser(token: String, title: String, body: String) {
        try {
            val message = Message.builder()
                .setToken(token)
                .putData("title", title)
                .putData("body", body)
                .build()

            print(message)

            FirebaseMessaging.getInstance().send(message)
        } catch (e: Exception) {
            println("Error sending notification to token: $token. Exception: ${e.message}")
        }
    }

    fun scheduleNotificationsForUpcomingLectures() {
        val lectures = lectureService.getUpcomingLectures()
        val today = LocalDate.now()

        lectures.forEach { lecture ->
            val lectureDate = lecture.date
            if (lectureDate != null) {
                val tokens = userService.getUsersTokens()

                tokens.forEach { token ->
                    sendNotificationToUser(
                        token,
                        "Palestra em breve!",
                        "A palestra ${lecture.name} acontecerá no próximo dia ${lecture.date?.dayOfMonth} às 16 horas. Não perca!"
                    )
                }
            } else {
                println("Lecture date is null for lecture: ${lecture.name}")
                throw Exception("Data de palestra nula: ${lecture.name}")
            }
        }
    }
}