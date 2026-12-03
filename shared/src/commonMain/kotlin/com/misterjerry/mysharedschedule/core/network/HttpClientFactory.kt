package com.misterjerry.mysharedschedule.core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json

object HttpClientFactory {
    fun create(): HttpClient{
        return HttpClient{
            install(ContentNegotiation){
                json()
            }
            install(Logging){
                logger=Logger.SIMPLE
                level= LogLevel.ALL
            }

            defaultRequest{
                url("http://localhost:8080") //TODO 나중에 localproperties로 옮겨야함
                contentType(ContentType.Application.Json)
            }
        }
    }
}