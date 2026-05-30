package com.example.module6_pr1.domain.repository

import com.example.module6_pr1.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}
