package com.radman2222.dong.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.radman2222.dong.domain.Currency
import java.time.LocalDate

@Entity(tableName = "groups")
data class GroupEntity(

    @PrimaryKey(autoGenerate = false)
    val id: Int,

    val name: String,

    val currency: Currency,

    val createdDate: LocalDate,

    val imagePath: String?
)