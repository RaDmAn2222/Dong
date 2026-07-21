package com.radman2222.dong.data.database.dao

import androidx.room.*
import com.radman2222.dong.data.database.entities.PersonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(person: PersonEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(people: List<PersonEntity>)

    @Update
    suspend fun update(person: PersonEntity)

    @Delete
    suspend fun delete(person: PersonEntity)

    @Query("DELETE FROM people WHERE groupId = :groupId")
    suspend fun deleteAllInGroup(groupId: Int)

    @Query("SELECT * FROM people WHERE groupId = :groupId ORDER BY name")
    fun getPeople(groupId: Int): Flow<List<PersonEntity>>

    @Query("SELECT * FROM people WHERE id = :personId")
    suspend fun getById(personId: Int): PersonEntity?

    @Query("SELECT COUNT(*) FROM people WHERE groupId = :groupId")
    suspend fun count(groupId: Int): Int

    @Query("SELECT * FROM people WHERE groupId = :groupId ORDER BY name")
    suspend fun getPeopleList(groupId: Int): List<PersonEntity>
}