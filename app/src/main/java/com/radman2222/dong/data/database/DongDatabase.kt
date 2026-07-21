package com.radman2222.dong.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.radman2222.dong.data.database.dao.ExpenseDao
import com.radman2222.dong.data.database.dao.ExpenseParticipantDao
import com.radman2222.dong.data.database.dao.GroupDao
import com.radman2222.dong.data.database.dao.PersonDao
import com.radman2222.dong.data.database.entities.ExpenseEntity
import com.radman2222.dong.data.database.entities.ExpenseParticipantCrossRef
import com.radman2222.dong.data.database.entities.GroupEntity
import com.radman2222.dong.data.database.entities.PersonEntity

@Database(
    entities = [
        GroupEntity::class,
        PersonEntity::class,
        ExpenseEntity::class,
        ExpenseParticipantCrossRef::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class DongDatabase : RoomDatabase() {

    abstract fun groupDao(): GroupDao

    abstract fun personDao(): PersonDao

    abstract fun expenseDao(): ExpenseDao

    abstract fun expenseParticipantDao(): ExpenseParticipantDao
}