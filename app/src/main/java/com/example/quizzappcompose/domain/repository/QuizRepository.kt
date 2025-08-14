package com.example.quizzappcompose.domain.repository

import com.example.quizzappcompose.domain.model.Quiz

interface QuizRepository {
    suspend fun getQuizzes(amount :Int ,category:Int, difficulty:String , type:String) : List<Quiz>
}