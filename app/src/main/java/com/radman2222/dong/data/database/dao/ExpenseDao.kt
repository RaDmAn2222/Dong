package com.radman2222.dong.data.database.dao

import androidx.room.*
import com.radman2222.dong.data.database.entities.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(expenses: List<ExpenseEntity>)

    @Update
    suspend fun update(expense: ExpenseEntity)

    @Delete
    suspend fun delete(expense: ExpenseEntity)

    @Query("DELETE FROM expenses WHERE groupId = :groupId")
    suspend fun deleteAllInGroup(groupId: Int)

    @Query("""
        SELECT *
        FROM expenses
        WHERE groupId = :groupId
        ORDER BY date DESC
    """)
    fun getExpenses(groupId: Int): Flow<List<ExpenseEntity>>

    @Query("""
        SELECT *
        FROM expenses
        WHERE id = :expenseId
    """)
    suspend fun getById(expenseId: Int): ExpenseEntity?

    @Query("""
        SELECT *
        FROM expenses
        WHERE purchaserId = :personId
    """)
    suspend fun getExpensesByPurchaser(personId: Int): List<ExpenseEntity>

    @Query("""
        SELECT COUNT(*)
        FROM expenses
        WHERE groupId = :groupId
    """)
    suspend fun count(groupId: Int): Int

    @Query("""
    SELECT *
    FROM expenses
    WHERE groupId = :groupId
    ORDER BY date DESC
    """)
    suspend fun getExpenseList(groupId: Int): List<ExpenseEntity>
}