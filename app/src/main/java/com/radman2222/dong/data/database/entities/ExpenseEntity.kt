package com.radman2222.dong.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal
import java.time.LocalDate

@Entity(
    tableName = "expenses",
    foreignKeys = [

        ForeignKey(
            entity = GroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["groupId"],
            onDelete = ForeignKey.CASCADE
        ),

        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["purchaserId"],
            onDelete = ForeignKey.CASCADE
        )

    ],
    indices = [
        Index("groupId"),
        Index("purchaserId")
    ]
)
data class ExpenseEntity(

    @PrimaryKey(autoGenerate = false)
    val id: Int,

    val groupId: Int,

    val title: String,

    val amount: BigDecimal,

    val purchaserId: Int,

    val date: LocalDate,

    val note: String?
)