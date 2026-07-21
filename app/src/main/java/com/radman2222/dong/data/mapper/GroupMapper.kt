package com.radman2222.dong.data.mapper

import com.radman2222.dong.data.database.entities.GroupEntity
import com.radman2222.dong.domain.Group

fun Group.toEntity(): GroupEntity =
    GroupEntity(
        id = getID(),
        name = getName(),
        currency = getCurrency(),
        createdDate = getCreatedDate(),
        imagePath = getImagePath()
    )

fun GroupEntity.toDomain(): Group =
    Group(
        id,
        name,
        currency,
        createdDate,
        imagePath
    )