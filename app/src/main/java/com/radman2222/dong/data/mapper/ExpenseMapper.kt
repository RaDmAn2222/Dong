package com.radman2222.dong.data.mapper

import com.radman2222.dong.data.database.entities.ExpenseEntity
import com.radman2222.dong.domain.Expense
import com.radman2222.dong.domain.Person

fun Expense.toEntity(groupId: Int): ExpenseEntity =
    ExpenseEntity(
        id = getID(),
        groupId = groupId,
        title = getTitle(),
        amount = getAmount(),
        purchaserId = getPurchaser().getID(),
        date = getDate(),
        note = getNote()
    )

fun ExpenseEntity.toDomain(
    purchaser: Person,
    participants: Set<Person>
): Expense =
    Expense(
        id,
        title,
        purchaser,
        participants,
        amount,
        date,
        note
    )