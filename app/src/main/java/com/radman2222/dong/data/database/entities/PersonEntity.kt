package com.radman2222.dong.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "people",
    foreignKeys = [
        ForeignKey(
            entity = GroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["groupId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("groupId")
    ]
)
data class PersonEntity(

    @PrimaryKey(autoGenerate = false)
    val id: Int,

    val groupId: Int,

    val name: String
)