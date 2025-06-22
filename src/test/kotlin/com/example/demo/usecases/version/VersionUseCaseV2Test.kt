package com.example.demo.usecases.version

import com.example.demo.controllers.version.VersionResponse
import com.example.demo.domains.version.Version
import com.example.demo.domains.version.VersionRepository
import com.example.demo.platforms.v2.TestExecutionContextV2
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk

class VersionUseCaseV2Test : DescribeSpec({
    
    describe("VersionUseCaseV2") {
        val mockVersionRepository = mockk<VersionRepository>()
        val testExecutionContext = TestExecutionContextV2.ofNonTransactional(mockVersionRepository)
        val useCase = VersionUseCaseV2(testExecutionContext)
        
        describe("getVersion") {
            it("バージョン情報を取得してVersionResponseを返す") {
                // Arrange
                val expectedVersion = Version(version = "2.0.0")
                val expectedResponse = VersionResponse(version = "2.0.0")
                
                every { mockVersionRepository.getVersion() } returns expectedVersion
                
                // Act
                val result = useCase.getVersion()
                
                // Assert
                result shouldBe expectedResponse
            }
        }
        
        describe("getVersion2") {
            it("repository(KClass, block)を使用してバージョン情報を取得する") {
                // Arrange
                val expectedVersion = Version(version = "2.1.0")
                val expectedResponse = VersionResponse(version = "2.1.0")
                
                every { mockVersionRepository.getVersion() } returns expectedVersion
                
                // Act
                val result = useCase.getVersion2()
                
                // Assert
                result shouldBe expectedResponse
            }
        }
    }
}) 