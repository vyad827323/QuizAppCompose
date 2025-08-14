package com.example.quizzappcompose.data.repository

import com.example.quizzappcompose.data.remote.QuizApi
import com.example.quizzappcompose.domain.model.Quiz
import com.example.quizzappcompose.domain.repository.QuizRepository

class QuizRepositoryImpl(val quizApi: QuizApi
) : QuizRepository {
    override suspend fun getQuizzes(
        amount: Int,
        category: Int,
        difficulty: String,
        type: String
    ): List<Quiz> {
        return quizApi.getQuizzes(amount,category,difficulty,type).results
    }
}