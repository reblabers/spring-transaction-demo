package com.example.demo.platforms

import com.example.demo.platforms.v1.ExecutionContextV1
import com.example.demo.platforms.v1.ExecutionContextV1Impl
import com.example.demo.platforms.v2.ExecutionContextV2
import com.example.demo.platforms.v2.ExecutionContextV2Impl
import org.springframework.context.ApplicationContext
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class ExecutionContextConfig {
    @Bean
    fun executionContextV1(): ExecutionContextV1 = ExecutionContextV1Impl()

    @Bean
    fun executionContextV2(applicationContext: ApplicationContext): ExecutionContextV2 = 
        ExecutionContextV2Impl(applicationContext)
}
