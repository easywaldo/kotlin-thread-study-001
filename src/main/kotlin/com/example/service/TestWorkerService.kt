package com.example.demo.service

import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import kotlinx.coroutines.launch
import kotlinx.coroutines.coroutineScope

@Service
class TestWorkerService {

    @Async
    suspend fun doWork() = coroutineScope {
        // 코루틴 스코프 내에서 launch 사용
        println("Starting work in coroutine: ${Thread.currentThread().name}")
        launch {
            // Simulate work
            println("Working in coroutine: ${Thread.currentThread().name}")
        }
        threadGroupTest()
    }

    suspend fun threadGroupTest() {
        val main = Thread.currentThread().threadGroup

        val runnable = Runnable {
            Thread.sleep(300)
            println("Running in thread: ${Thread.currentThread().name}")
        }
        val threadGroup1 = ThreadGroup("Custom-Group-1")
        val thread1 = Thread(threadGroup1, runnable, "Custom-Thread-1")

        val subGroup = ThreadGroup(threadGroup1, "Sub-Group")
        val thread2 = Thread(subGroup, runnable, "Custom-Thread-2")

        val threadGroup2 = ThreadGroup("Custom-Group-2")
        val thread3 = Thread(threadGroup2, runnable, "Custom-Thread-3")

        thread1.start()
        thread2.start()
        thread3.start()

        println(">>List of Thread Groups: " + main.getName() 
        + ", Active Thread Group: " + main.activeGroupCount()
        + ", Active Threads: " + main.activeCount())

        main.list()
    }
}