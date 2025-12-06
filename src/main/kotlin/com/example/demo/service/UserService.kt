package com.example.demo.service

import com.example.demo.entity.User
import com.example.demo.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val repo: UserRepository) {

    fun findAll(): List<User> = repo.findAll()

    fun findById(id: Long): User =
        repo.findById(id).orElseThrow { RuntimeException("User not found") }

    fun create(user: User): User = repo.save(user)

    fun update(id: Long, updated: User): User {
        val existing = findById(id)
        val saved = existing.copy(
            name = updated.name,
            email = updated.email
        )
        return repo.save(saved)
    }

    fun delete(id: Long) = repo.deleteById(id)
}
