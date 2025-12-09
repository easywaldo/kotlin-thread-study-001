package com.example.demo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import com.example.demo.service.TestWorkerService

@RestController
class TestController(
    private val testWorkerService: TestWorkerService
) {

    @GetMapping("/test")
    suspend fun test(): String {
        testWorkerService.doWork()
        return "Test successful"
    }
}