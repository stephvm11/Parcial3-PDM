package com.example.pdm_00097524.RankeUca.data.remote.api.Question

import com.example.pdm_00097524.RankeUca.data.local.database.entities.QuestionEntity
import com.example.pdm_00097524.RankeUca.data.model.Question
import com.example.pdm_00097524.RankeUca.data.remote.api.Option.OptionDTO
import kotlinx.serialization.Serializable

@Serializable
data class QuestionDTO(
    val id: Int,
    val text: String,
)

fun QuestionDTO.toModel(): Question {
    return Question(
        id = id,
        title = text,
        optionCount = 0,
    )
}

fun QuestionDTO.toEntity(): QuestionEntity {
    return QuestionEntity(
        id = id,
        title = text,

    )
}