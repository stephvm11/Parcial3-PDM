package com.example.pdm_00097524.RankeUca.data.local.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.pdm_00097524.RankeUca.data.model.Question
import com.example.pdm_00097524.RankeUca.data.remote.api.Option.OptionDTO

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey
    val id: Int = 0,
    val title: String,
)

fun QuestionEntity.toModel(): Question {
    return Question(
        id = id,
        title = title,
        optionCount = 0
    )
}