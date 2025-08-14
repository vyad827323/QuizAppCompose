package com.example.quizzappcompose.domain.di

import com.example.quizzappcompose.domain.repository.QuizRepository
import com.example.quizzappcompose.domain.usecases.GetQuizzesUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
object DomainModule {


    @Provides
    @Singleton
    fun provideGetQuizzesUseCases(quizRepository: QuizRepository): GetQuizzesUseCases{
        return GetQuizzesUseCases(quizRepository)
    }
}