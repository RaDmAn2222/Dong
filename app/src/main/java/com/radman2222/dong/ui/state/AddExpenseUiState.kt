package com.radman2222.dong.ui.state

import com.radman2222.dong.domain.Person
import java.time.LocalDate

data class AddExpenseUiState(

    val title: String = "",

    val amount: String = "",

    val purchaser: Person? = null,

    val participants: Map<Person, Boolean> = emptyMap(),

    val date: LocalDate? = null,

    val note: String = ""

)