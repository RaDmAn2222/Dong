package com.radman2222.dong.ui.navigation

object Routes {

    const val Splash = "splash"

    const val Home = "home"

    const val AddGroup = "add_group"

    const val Group = "group/{groupID}"
    fun group(groupID: Int) = "group/$groupID"

    const val EditGroup = "edit_group/{groupID}"
    fun editGroup(groupID: Int) = "edit_group/$groupID"

    const val AddExpense = "add_expense/{groupID}"
    fun addExpense(groupID: Int) = "add_expense/$groupID"

    const val Expense = "expense/{groupID}/{expenseID}"
    fun expense(groupID: Int, expenseID: Int) =
        "expense/$groupID/$expenseID"

    const val EditExpense = "edit_expense/{groupID}/{expenseID}"
    fun editExpense(groupID: Int, expenseID: Int) = "edit_expense/$groupID/$expenseID"

    const val AddPerson = "add_person/{groupID}"
    fun addPerson(groupID: Int) = "add_person/$groupID"

    const val Person = "person/{groupID}/{personID}"
    fun person(groupID: Int, personID: Int) = "person/$groupID/$personID"

    const val EditPerson = "edit_person/{groupID}/{personID}"
    fun editPerson(groupID: Int, personID: Int) = "edit_person/$groupID/$personID"

    const val Insights = "insights"

    const val Settings = "settings"

    const val Currency = "currency"

    const val Theme = "theme"

    const val About = "about"

}