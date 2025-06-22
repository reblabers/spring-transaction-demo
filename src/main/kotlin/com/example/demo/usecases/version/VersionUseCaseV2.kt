package com.example.demo.usecases.version

import com.example.demo.controllers.version.VersionResponse
import com.example.demo.platforms.v2.ExecutionContextV2
import com.example.demo.platforms.v2.repository
import com.example.demo.domains.version.VersionRepository
import org.springframework.stereotype.Component

@Component
class VersionUseCaseV2(
    private val executionContext: ExecutionContextV2
) {
    fun getVersion(): VersionResponse = executionContext.execute {
        val version = repository<VersionRepository>().getVersion()
        VersionResponse(version = version.version)
    }
    
    fun getVersion2(): VersionResponse = executionContext.execute {
        val version2 = repository(VersionRepository::class) { it.getVersion() }
        VersionResponse(version = version2.version)
    }
}
