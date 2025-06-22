package com.example.demo.usecases.version

import com.example.demo.controllers.version.VersionResponse
import com.example.demo.domains.version.Version
import com.example.demo.domains.version.VersionRepository
import com.example.demo.platforms.v1.TestExecutionContextV1
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk

class VersionUseCaseV1Test : DescribeSpec({
    
    describe("VersionUseCaseV1") {
        val mockVersionRepository = mockk<VersionRepository>()
        val testExecutionContext = TestExecutionContextV1()
        val useCase = VersionUseCaseV1(mockVersionRepository, testExecutionContext)
        
        describe("getVersion") {
            it("バージョン情報を取得してVersionResponseを返す") {
                // Arrange
                val expectedVersion = Version(version = "1.0.0")
                val expectedResponse = VersionResponse(version = "1.0.0")
                
                every { mockVersionRepository.getVersion() } returns expectedVersion
                
                // Act
                val result = useCase.getVersion()
                
                // Assert
                result shouldBe expectedResponse
            }
        }
    }
})
