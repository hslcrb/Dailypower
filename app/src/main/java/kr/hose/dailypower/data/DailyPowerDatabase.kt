package kr.hose.dailypower.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RoutineDao {
    @Query("SELECT * FROM routine_repositories")
    fun getAllRepositories(): Flow<List<RoutineRepository>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepository(repository: RoutineRepository)

    @Query("SELECT * FROM routine_commits WHERE repositoryId = :repositoryId ORDER BY timestamp DESC")
    fun getCommitsByRepository(repositoryId: String): Flow<List<RoutineCommit>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCommit(commit: RoutineCommit)

    @Update
    suspend fun updateRepository(repository: RoutineRepository)
}

@Database(entities = [RoutineRepository::class, RoutineCommit::class], version = 1)
abstract class DailyPowerDatabase : RoomDatabase() {
    abstract fun routineDao(): RoutineDao
}
