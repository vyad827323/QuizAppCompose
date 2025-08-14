package com.example.quizzappcompose.data.remote.dto

import com.example.quizzappcompose.domain.model.Quiz

data class QuizResponse(
    val response_code: Int,
    val results: List<Quiz>
)