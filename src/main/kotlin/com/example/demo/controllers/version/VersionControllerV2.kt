package com.example.demo.controllers.version

import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.http.ResponseEntity
import com.example.demo.usecases.version.VersionUseCaseV2

@RestController
@RequestMapping("/v2")
class VersionControllerV2(
    private val versionUseCase: VersionUseCaseV2
) {
    @GetMapping("/version")
    fun getVersion(): ResponseEntity<VersionResponse> {
        val result = versionUseCase.getVersion()
        return ResponseEntity.ok(result)
    }
    
    @GetMapping("/version2")
    fun getVersion2(): ResponseEntity<VersionResponse> {
        val result = versionUseCase.getVersion2()
        return ResponseEntity.ok(result)
    }
} 