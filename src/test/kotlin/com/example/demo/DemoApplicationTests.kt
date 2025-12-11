package com.example.demo

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class DemoApplicationTests {

	@Test
	fun contextLoads() {
		println("Test executed")	
	}

	@Test
	fun interruptThreadTest() {
		val thread = Thread {
			try {
				while (true) {
					println("Thread is running")
					Thread.sleep(100)
				}
			} catch (e: InterruptedException) {
				println("Thread was interrupted")
			}
		}

		thread.start()
		Thread.sleep(300)
		println(thread.isInterrupted)
		thread.interrupt()
		println(thread.isInterrupted)
		thread.join()
		println("Main thread finished")
	}

}
