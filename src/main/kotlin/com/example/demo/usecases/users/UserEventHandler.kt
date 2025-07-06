package com.example.demo.usecases.users

import org.slf4j.LoggerFactory
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component
class UserEventHandler {
    
    private val logger = LoggerFactory.getLogger(UserEventHandler::class.java)
    
    @EventListener
    fun handleCreateUserEvent(event: CreateUserEvent) {
        logger.info("CreateUserEventを受信しました: userId={}, name={}", event.userId.value, event.name)
        
        // 実際のユースケースではここで何らかの処理を行う
        // 例: メール送信、監査ログ記録、外部APIへの通知など
        logger.info("ユーザー作成処理を完了しました: userId={}", event.userId.value)
    }
} 