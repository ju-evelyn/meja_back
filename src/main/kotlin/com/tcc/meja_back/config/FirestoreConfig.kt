package com.tcc.meja_back.config

import com.google.auth.oauth2.GoogleCredentials
import com.google.cloud.firestore.Firestore
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.cloud.FirestoreClient
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class FirestoreConfig {

    @Bean
    fun firestore(): Firestore {
        if (FirebaseApp.getApps().isEmpty()) {
            val options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.getApplicationDefault())
                .setProjectId("meja-app-434716")  // Defina seu ID de projeto
                .build()

            FirebaseApp.initializeApp(options)
        }
        return FirestoreClient.getFirestore()
    }
}