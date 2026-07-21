package com.radman2222.dong.data.mapper

import com.radman2222.dong.data.database.entities.PersonEntity
import com.radman2222.dong.domain.Person

fun Person.toEntity(groupId: Int): PersonEntity =
    PersonEntity(
        id = getID(),
        groupId = groupId,
        name = getName()
    )

fun PersonEntity.toDomain(): Person =
    Person(
        id,
        name
    )