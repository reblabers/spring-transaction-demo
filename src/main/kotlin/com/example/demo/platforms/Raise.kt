package com.example.demo.platforms

interface Raise<E : Exception> {
    fun raise(error: E): Nothing = throw error
}
