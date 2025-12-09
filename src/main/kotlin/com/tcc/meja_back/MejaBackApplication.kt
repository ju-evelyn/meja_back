package com.tcc.meja_back

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MejaBackApplication

fun main(args: Array<String>) {

    val port = System.getenv("PORT") ?: "8080"
    System.setProperty("server.port", port)

    runApplication<MejaBackApplication>(*args)
}
