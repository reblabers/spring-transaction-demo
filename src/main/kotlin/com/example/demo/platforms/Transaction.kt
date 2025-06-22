package com.example.demo.platforms

sealed class Transaction {
    object Closed : Transaction()
    object Opened : Transaction()
}