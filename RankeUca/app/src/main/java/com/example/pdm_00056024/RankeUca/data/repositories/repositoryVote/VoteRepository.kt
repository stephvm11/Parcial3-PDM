package com.example.pdm_00056024.RankeUca.data.repositories.repositoryVote

import com.example.pdm_00097524.RankeUca.data.model.Option
import kotlinx.coroutines.flow.Flow

interface VoteRepository {
    suspend fun createVote(): Flow<List<Option>>


}