package com.radman2222.dong.repository

import com.radman2222.dong.data.database.dao.ExpenseDao
import com.radman2222.dong.data.database.dao.ExpenseParticipantDao
import com.radman2222.dong.data.database.dao.GroupDao
import com.radman2222.dong.data.database.dao.PersonDao
import com.radman2222.dong.data.database.entities.ExpenseParticipantCrossRef
import com.radman2222.dong.data.database.entities.GroupEntity
import com.radman2222.dong.data.mapper.toDomain
import com.radman2222.dong.data.mapper.toEntity
import com.radman2222.dong.domain.Group
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.domain.Expense
import com.radman2222.dong.domain.Person
import java.math.BigDecimal
import java.time.LocalDate

class DongRepository(

    private val groupDao: GroupDao,
    private val personDao: PersonDao,
    private val expenseDao: ExpenseDao,
    private val expenseParticipantDao: ExpenseParticipantDao

) {

    private suspend fun buildGroup(
        entity: GroupEntity
    ): Group {

        val group = entity.toDomain()

        val people =
            personDao
                .getPeopleList(group.id)
                .map { it.toDomain() }

        group.addPeople(people)

        val expenses =
            expenseDao
                .getExpenseList(group.id)

        for (expenseEntity in expenses) {

            val purchaser =
                people.first {
                    it.id == expenseEntity.purchaserId
                }

            val participantIds =
                expenseParticipantDao
                    .getParticipantIds(expenseEntity.id)

            val participants =
                people.filter {
                    it.id in participantIds
                }.toSet()

            group.addExpense(

                expenseEntity.toDomain(
                    purchaser,
                    participants
                )

            )
        }

        return group
    }

    fun getGroups(): Flow<List<Group>> {

        return groupDao
            .getAll()
            .map { entities ->

                val groups = mutableListOf<Group>()

                for (entity in entities) {
                    groups.add(buildGroup(entity))
                }

                groups
            }
    }

    suspend fun getGroup(groupId: Int): Group? {

        val entity =
            groupDao.getById(groupId)
                ?: return null

        return buildGroup(entity)
    }

    suspend fun addGroup(group: Group) {
        groupDao.insert(group.toEntity())
    }

    suspend fun addGroup(
        name: String,
        currency: Currency
    ): Group {

        val group =
            Group(
                name,
                currency
            )

        groupDao.insert(group.toEntity())

        return group
    }

    suspend fun addGroup(
        name: String,
        currency: Currency,
        imagePath: String?
    ): Group {

        val group =
            Group(
                name,
                currency,
                imagePath
            )

        groupDao.insert(group.toEntity())

        return group
    }

    suspend fun updateGroup(
        groupId: Int,
        name: String,
        currency: Currency,
        imagePath: String?
    ) {

        val entity =
            groupDao.getById(groupId)
                ?: return

        if (entity.id != groupId)
            return

        groupDao.update(
            entity.copy(
                name = name,
                currency = currency,
                imagePath = imagePath ?: entity.imagePath
            )
        )
    }

    suspend fun removeGroup(group: Group) {
        groupDao.delete(group.toEntity())
    }

    suspend fun removeGroup(groupId: Int) {

        val entity =
            groupDao.getById(groupId)
                ?: return

        groupDao.delete(entity)
    }


    suspend fun findGroup(groupId: Int): Group? =
        getGroup(groupId)

    suspend fun findGroup(name: String): Group? {

        val groups = getGroups()

        // We'll improve this later.
        return null
    }

    suspend fun clear() {
        groupDao.deleteAll()
    }

    suspend fun addPerson(
        name: String,
        groupId: Int
    ): Person {

        val person = Person(name)

        personDao.insert(
            person.toEntity(groupId)
        )

        return person
    }

    suspend fun getPeople(
        groupId: Int
    ): Set<Person> {

        return personDao
            .getPeopleList(groupId)
            .map {
                it.toDomain()
            }
            .toSet()
    }

    suspend fun getPerson(
        groupId: Int,
        personId: Int
    ): Person? {

        val entity =
            personDao.getById(personId)
                ?: return null

        if (entity.groupId != groupId)
            return null

        return entity.toDomain()
    }

    suspend fun updatePerson(
        groupId: Int,
        personId: Int,
        name: String?
    ) {

        val entity =
            personDao.getById(personId)
                ?: return

        if (entity.groupId != groupId)
            return

        personDao.update(
            entity.copy(
                name = name ?: entity.name
            )
        )
    }

    suspend fun deletePerson(
        groupId: Int,
        personId: Int
    ) {

        val entity =
            personDao.getById(personId)
                ?: return

        if (entity.groupId != groupId)
            return

        personDao.delete(entity)
    }

    suspend fun addExpense(
        groupId: Int,
        title: String,
        purchaser: Person?,
        participants: Set<Person>,
        amount: BigDecimal,
        date: LocalDate?,
        note: String
    ): Expense {

        requireNotNull(purchaser)

        val expense = Expense(
            title,
            purchaser,
            participants,
            amount,
            date ?: LocalDate.now(),
            note
        )

        expenseDao.insert(
            expense.toEntity(groupId)
        )

        expenseParticipantDao.insertAll(

            participants.map {

                ExpenseParticipantCrossRef(
                    expenseId = expense.id,
                    personId = it.id
                )

            }

        )

        return expense
    }

    suspend fun getExpense(
        groupId: Int,
        expenseId: Int
    ): Expense? {

        return getGroup(groupId)
            ?.findExpense(expenseId)
    }

    suspend fun deleteExpense(
        groupId: Int,
        expenseId: Int
    ) {

        val expense =
            expenseDao.getById(expenseId)
                ?: return

        if (expense.groupId != groupId)
            return

        expenseParticipantDao.deleteByExpense(expenseId)

        expenseDao.delete(expense)
    }

    suspend fun updateExpense(
        groupId: Int,
        expenseId: Int,
        title: String,
        purchaser: Person?,
        participants: Set<Person>,
        amount: BigDecimal,
        date: LocalDate?,
        note: String
    ) {

        requireNotNull(purchaser)

        val old =
            expenseDao.getById(expenseId)
                ?: return

        expenseDao.update(

            old.copy(
                title = title,
                purchaserId = purchaser.id,
                amount = amount,
                date = date ?: old.date,
                note = note
            )

        )

        expenseParticipantDao.deleteByExpense(expenseId)

        expenseParticipantDao.insertAll(

            participants.map {

                ExpenseParticipantCrossRef(
                    expenseId = expenseId,
                    personId = it.id
                )

            }

        )
    }

    private suspend fun getAllGroupsList(): List<Group> {

        val entities = groupDao.getAllList()

        return entities.map { entity ->
            buildGroup(entity)
        }
    }

    suspend fun totalExpensesUSD(): BigDecimal {
        val groups = getAllGroupsList()
        var total = BigDecimal.ZERO
        for (group in groups) {
            if (group.getCurrency() == Currency.USD) {
                total = total.add(group.totalExpenses())
            }
        }
        return total
    }

    suspend fun totalExpensesIRT(): BigDecimal {
        val groups = getAllGroupsList()
        var total = BigDecimal.ZERO
        for (group in groups) {
            if (group.getCurrency() == Currency.IRT) {
                total = total.add(group.totalExpenses())
            }
        }
        return total
    }

    suspend fun biggestExpenseUSD(): BigDecimal {
        val groups = getAllGroupsList()
        var biggest = BigDecimal.ZERO
        for (group in groups) {
            if (group.getCurrency() == Currency.USD) {
                for (expense in group.getExpenses()) {
                    if (expense.getAmount().compareTo(biggest) > 0) {
                        biggest = expense.getAmount()
                    }
                }
            }
        }
        return biggest
    }

    suspend fun biggestExpenseIRT(): BigDecimal {
        val groups = getAllGroupsList()
        var biggest = BigDecimal.ZERO
        for (group in groups) {
            if (group.getCurrency() == Currency.IRT) {
                for (expense in group.getExpenses()) {
                    if (expense.getAmount().compareTo(biggest) > 0) {
                        biggest = expense.getAmount()
                    }
                }
            }
        }
        return biggest
    }

    suspend fun mostActiveGroup(): String {
        val groups = getAllGroupsList()
        var mostExpenses = 0
        var mostExpensesGroup = ""
        for (group in groups) {
            if (group.getExpenses().size > mostExpenses) {
                mostExpenses = group.getExpenses().size
                mostExpensesGroup = group.getName()
            }
        }
        return mostExpensesGroup
    }

    suspend fun averageExpensesUSD(): BigDecimal {
        val groups = getAllGroupsList()
        var total = BigDecimal.ZERO
        var expenseCount = 0

        for (group in groups) {

            if (group.getCurrency() == Currency.USD) {

                for (expense in group.getExpenses()) {
                    total = total.add(expense.getAmount())
                    expenseCount++
                }

            }

        }

        if (expenseCount == 0) {
            return BigDecimal.ZERO
        }

        return total.divide(
            BigDecimal.valueOf(expenseCount.toLong()),
            2,
            java.math.RoundingMode.HALF_UP
        )
    }

    suspend fun averageExpensesIRT(): BigDecimal {
        val groups = getAllGroupsList()
        var total = BigDecimal.ZERO
        var expenseCount = 0

        for (group in groups) {

            if (group.getCurrency() == Currency.IRT) {

                for (expense in group.getExpenses()) {
                    total = total.add(expense.getAmount())
                    expenseCount++
                }

            }

        }

        if (expenseCount == 0) {
            return BigDecimal.ZERO
        }

        return total.divide(
            BigDecimal.valueOf(expenseCount.toLong()),
            2,
            java.math.RoundingMode.HALF_UP
        )
    }

    suspend fun whoPaidMostUSD(): String {
        val groups = getAllGroupsList()
        val totals = mutableMapOf<Person, BigDecimal>()
        for (group in groups) {
            if (group.getCurrency() == Currency.USD) {
                for (expense in group.getExpenses()) {
                    val purchaser = expense.getPurchaser()
                    val amount = expense.getAmount()

                    totals[purchaser] = totals.getOrDefault(purchaser, BigDecimal.ZERO).add(amount)
                }
            }
        }
        val person = totals.maxByOrNull { it.value }?.key
        return person?.getName() ?: ""
    }

    suspend fun whoPaidMostIRT(): String {
        val groups = getAllGroupsList()
        val totals = mutableMapOf<Person, BigDecimal>()
        for (group in groups) {
            if (group.getCurrency() == Currency.IRT) {
                for (expense in group.getExpenses()) {
                    val purchaser = expense.getPurchaser()
                    val amount = expense.getAmount()

                    totals[purchaser] = totals.getOrDefault(purchaser, BigDecimal.ZERO).add(amount)
                }
            }
        }
        val person = totals.maxByOrNull { it.value }?.key
        return person?.getName() ?: ""
    }

}