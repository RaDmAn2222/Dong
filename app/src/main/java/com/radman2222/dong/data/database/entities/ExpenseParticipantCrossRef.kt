package com.radman2222.dong.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "expense_participants",
    primaryKeys = ["expenseId", "personId"],
    foreignKeys = [

        ForeignKey(
            entity = ExpenseEntity::class,
            parentColumns = ["id"],
            childColumns = ["expenseId"],
            onDelete = ForeignKey.CASCADE
        ),

        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["personId"],
            onDelete = ForeignKey.CASCADE
        )

    ],
    indices = [
        Index("expenseId"),
        Index("personId")
    ]
)
data class ExpenseParticipantCrossRef(

    val expenseId: Int,

    val personId: Int
)