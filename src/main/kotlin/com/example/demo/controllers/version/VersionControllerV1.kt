package com.example.demo.controllers.version

import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.http.ResponseEntity
import com.example.demo.usecases.version.VersionUseCaseV1

@RestController
@RequestMapping("/v1")
class VersionControllerV1(
    private val versionUseCase: VersionUseCaseV1
) {
    @GetMapping("/version")
    fun getVersion(): ResponseEntity<VersionResponse> {
        val result = versionUseCase.getVersion()
        return ResponseEntity.ok(result)
    }
} 