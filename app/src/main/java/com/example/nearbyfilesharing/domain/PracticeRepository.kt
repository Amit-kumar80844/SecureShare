package com.example.nearbyfilesharing.domain

interface PracticeRepository {
    suspend fun getData(): List<String>
}