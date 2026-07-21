package com.radman2222.dong.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.radman2222.dong.data.database.entities.ExpenseParticipantCrossRef

@Dao
interface ExpenseParticipantDao {

    @Insert
    suspend fun insert(ref: ExpenseParticipantCrossRef)

    @Insert
    suspend fun insertAll(refs: List<ExpenseParticipantCrossRef>)

    @Query("SELECT * FROM expense_participants WHERE expenseId = :expenseId")
    suspend fun getByExpense(expenseId: Int): List<ExpenseParticipantCrossRef>

    @Query("DELETE FROM expense_participants WHERE expenseId = :expenseId")
    suspend fun deleteByExpense(expenseId: Int)

    @Query("""
    SELECT personId
    FROM expense_participants
    WHERE expenseId = :expenseId
    """)
    suspend fun getParticipantIds(expenseId: Int): List<Int>
}