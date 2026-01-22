package com.ruxbit.somefeature

import android.content.Context
import android.util.Log
import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

@Entity(tableName = "app_int")
data class AppIntEntity(
    @PrimaryKey val id: Int = 0, // всегда 0 -> единственная строка
    @ColumnInfo(name = "value") val value: Int
)

@Dao
interface AppIntDao {

    @Query("SELECT value FROM app_int WHERE id = 0")
    suspend fun readOnce(): Int?

    @Query("SELECT value FROM app_int WHERE id = 0")
    fun observe(): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: AppIntEntity)
}

@Database(
    entities = [AppIntEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appIntDao(): AppIntDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app.db"
                ).build().also { INSTANCE = it }
            }
    }
}

class SingleIntStorage(
    private val dao: AppIntDao,
    private val defaultValue: Int = 0
) {
    fun observe(): Flow<Int> =
        dao.observe().map { it ?: defaultValue }

    suspend fun get(): Int = withContext(Dispatchers.IO) {
        dao.readOnce() ?: defaultValue
    }

    suspend fun set(value: Int) = withContext(Dispatchers.IO) {
        dao.upsert(AppIntEntity(value = value))
    }
}

class SomeUseCase @Inject constructor(val context: Context) {
    suspend fun dodo() {

        val db = AppDatabase.get(context)
        val storage = SingleIntStorage(db.appIntDao())

        storage.set(1)
        Log.i("asdf", "${storage.get()}")
        storage.set(3)
        Log.i("asdf", "${storage.get()}")
        storage.set(12312)
        Log.i("asdf", "${storage.get()}")
    }
}