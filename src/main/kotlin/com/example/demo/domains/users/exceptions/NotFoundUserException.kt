package com.example.demo.domains.users.exceptions

class NotFoundUserException(message: String) : Exception(message)

object RaiseNotFoundUserException : com.example.demo.platforms.Raise<NotFoundUserException>
