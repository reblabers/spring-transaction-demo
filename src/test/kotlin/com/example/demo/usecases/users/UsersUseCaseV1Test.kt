package com.example.demo.usecases.users

import com.example.demo.controllers.users.UserResponse
import com.example.demo.domains.users.User
import com.example.demo.domains.users.UserId
import com.example.demo.domains.users.UserTransactionalRepository
import com.example.demo.platforms.Transaction
import com.example.demo.platforms.v1.TestExecutionContextV1
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk

class UsersUseCaseV1Test : DescribeSpec({
    
    describe("UsersUseCaseV1") {
        val mockUserRepository = mockk<UserTransactionalRepository>()
        val testExecutionContext = TestExecutionContextV1()
        val useCase = UsersUseCaseV1(mockUserRepository, testExecutionContext)
        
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
                
                every { mockUserRepository.findById(userId, Transaction.Opened) } returns expectedUser
                
                // Act
                val result = useCase.getUserById(userId)
                
                // Assert
                result shouldBe expectedResponse
            }
        }
    }
})
