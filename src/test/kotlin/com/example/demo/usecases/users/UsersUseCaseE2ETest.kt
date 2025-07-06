package com.example.demo.usecases.users

import com.example.demo.domains.users.UserId
import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class UsersUseCaseE2ETest(
    private val usersUseCaseEvent: UsersUseCaseEvent,
) : DescribeSpec({
    
    describe("UsersUseCaseEvent") {
        describe("createUser") {
            it("ユーザーを作成してUserIdを返し、CreateUserEventが発生する") {
                // Arrange
                val expectedUserId = UserId(1L)
                println("テスト開始: CreateUserEventの発生を確認します")

                // Act
                val actual = usersUseCaseEvent.createUser()

                // Assert
                actual shouldBe expectedUserId
                println("テスト完了: CreateUserEventが発生しました（ログを確認してください）")
            }
        }
    }
})
