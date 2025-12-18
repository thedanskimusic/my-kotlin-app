package org.example

import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.testing.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class AppTest {
    @Test
    fun testHelloEndpointReturnsSuccess() = testApplication {
        application {
            module()
        }
        
        val response = client.get("/api/hello")
        assertEquals(HttpStatusCode.OK, response.status)
    }
    
    @Test
    fun testHelloEndpointReturnsCorrectJson() = testApplication {
        application {
            module()
        }
        
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        
        val response = client.get("/api/hello")
        val message: Message = response.body()
        
        assertEquals("Hello from Kotlin!", message.message)
        assertNotNull(message.timestamp, "timestamp should not be null")
        assertTrue(message.timestamp > 0, "timestamp should be positive")
    }
    
    @Test
    fun testHelloEndpointHasCorrectContentType() = testApplication {
        application {
            module()
        }
        
        val response = client.get("/api/hello")
        val contentType = response.headers[HttpHeaders.ContentType]
        
        assertNotNull(contentType, "Content-Type header should be present")
        assertTrue(
            contentType?.contains("application/json") == true,
            "Content-Type should be application/json, got: $contentType"
        )
    }
    
    @Test
    fun testInvalidRouteReturns404() = testApplication {
        application {
            module()
        }
        
        val response = client.get("/api/invalid")
        assertEquals(HttpStatusCode.NotFound, response.status)
    }
    
    @Test
    fun testRootPathReturns404() = testApplication {
        application {
            module()
        }
        
        val response = client.get("/")
        assertEquals(HttpStatusCode.NotFound, response.status)
    }
}
