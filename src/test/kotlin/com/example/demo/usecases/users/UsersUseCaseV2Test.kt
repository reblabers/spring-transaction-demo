package com.example.demo.usecases.users

import com.example.demo.controllers.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserRepository
import com.example.demo.platforms.v2.TestExecutionContextV2
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk

class UsersUseCaseV2Test : DescribeSpec({
    
    describe("UsersUseCaseV2") {
        val mockUserRepository = mockk<UserRepository>()
        val testExecutionContext = TestExecutionContextV2.ofTransactional(mockUserRepository)
        val useCase = UsersUseCaseV2(testExecutionContext)
        
        describe("getUserById") {
            it("存在するユーザーIDを指定した場合、UserResponseを返す") {
                // Arrange
                val userId = UserId(1L)
                val expectedUser = User(
                    id = userId,
                    name = "テストユーザー",
                    email = "test@example.com"
                )
                val expectedResponse = UserResponse(
                    id = 1L,
                    name = "テストユーザー",
                    email = "test@example.com"
                )
                
                every { mockUserRepository.findById(userId) } returns expectedUser
                
                // Act
                val result = useCase.getUserById(userId)
                
                // Assert
                result shouldBe expectedResponse
            }
        }
    }
}) 