package com.example.demo.usecases.version

import com.example.demo.controllers.version.VersionResponse
import com.example.demo.platforms.v1.ExecutionContextV1
import com.example.demo.domains.version.VersionRepository
import org.springframework.stereotype.Component

@Component
class VersionUseCaseV1(
    private val versionRepository: VersionRepository,
    private val executionContext: ExecutionContextV1
) {
    fun getVersion(): VersionResponse = executionContext.execute {
        val version = versionRepository.getVersion()
        VersionResponse(version = version.version)
    }
} 