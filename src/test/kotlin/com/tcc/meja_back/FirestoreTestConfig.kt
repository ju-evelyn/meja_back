package com.tcc.meja_back

import com.google.api.core.ApiFuture
import com.google.cloud.firestore.CollectionReference
import com.google.cloud.firestore.DocumentReference
import com.google.cloud.firestore.DocumentSnapshot
import com.google.cloud.firestore.Firestore
import com.google.firebase.cloud.FirestoreClient
import org.mockito.ArgumentMatchers.any
import org.mockito.Mockito
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean


@TestConfiguration
class FirestoreTestConfig {
    @Bean
    fun firestore(): Firestore {
        // Mock Firestore
        val firestoreMock = Mockito.mock(Firestore::class.java)

        Mockito.`when`(FirestoreClient.getFirestore()).thenReturn(firestoreMock)

        // Mock da CollectionReference
        val collectionMock = collectionReference()
        Mockito.`when`(firestoreMock.collection(any())).thenReturn(collectionMock)

        return firestoreMock
    }

    @Bean
    fun collectionReference(): CollectionReference {
        // Mock CollectionReference
        val collectionMock = Mockito.mock(CollectionReference::class.java)

        // Mock do DocumentReference
        val documentMock = documentReference()
        Mockito.`when`(collectionMock.document(Mockito.anyString())).thenReturn(documentMock)

        return collectionMock
    }

    @Bean
    fun documentReference(): DocumentReference {
        // Mock DocumentReference
        val documentMock = Mockito.mock(DocumentReference::class.java)

        // Mock do DocumentSnapshot
        val documentSnapshotMock = documentSnapshot()
        Mockito.`when`(documentMock.get())
            .thenReturn(Mockito.mock(ApiFuture::class.java) as ApiFuture<DocumentSnapshot>)
        Mockito.`when`(documentMock.get().get()).thenReturn(documentSnapshotMock)

        return documentMock
    }

    @Bean
    fun documentSnapshot(): DocumentSnapshot {
        // Mock DocumentSnapshot
        return Mockito.mock(DocumentSnapshot::class.java)
    }
}