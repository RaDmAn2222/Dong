package com.radman2222.dong.data.mapper

import com.radman2222.dong.data.database.entities.ExpenseParticipantCrossRef
import com.radman2222.dong.domain.Expense
import com.radman2222.dong.domain.Person

fun Expense.toParticipantRefs(): List<ExpenseParticipantCrossRef> =
    getParticipants().map {
        ExpenseParticipantCrossRef(
            expenseId = getID(),
            personId = it.getID()
        )
    }