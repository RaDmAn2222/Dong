package com.radman2222.dong.data.database.dao

import androidx.room.*
import com.radman2222.dong.data.database.entities.GroupEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GroupDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(group: GroupEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(groups: List<GroupEntity>)

    @Update
    suspend fun update(group: GroupEntity)

    @Delete
    suspend fun delete(group: GroupEntity)

    @Query("DELETE FROM groups")
    suspend fun deleteAll()

    @Query("SELECT * FROM groups ORDER BY createdDate DESC")
    fun getAll(): Flow<List<GroupEntity>>

    @Query("SELECT * FROM groups WHERE id = :groupId")
    suspend fun getById(groupId: Int): GroupEntity?

    @Query("SELECT COUNT(*) FROM groups")
    suspend fun count(): Int

    @Query("SELECT * FROM groups ORDER BY createdDate DESC")
    suspend fun getAllList(): List<GroupEntity>
}