package com.example.nearbyfilesharing.data

import com.example.nearbyfilesharing.domain.PracticeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PracticeRepositoryImpl @Inject constructor(): PracticeRepository {
    override suspend fun getData(): List<String> {
        return withContext(Dispatchers.IO){
            delay(2000)
            listOf(
                "File 1",
                "File 2",
                "File 3"
            )
        }
    }
}