package kr.hose.dailypower.data

import androidx.room.*
import java.util.*

/**
 * 루틴 저장소 엔티티 (Git의 Repository 개념)
 */
@Entity(tableName = "routine_repositories")
data class RoutineRepository(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String, // 루틴 이름
    val description: String, // 루틴 설명
    val createdAt: Long = System.currentTimeMillis(),
    val currentCommitHash: String? = null // 현재 가리키고 있는 커밋 (HEAD)
)

/**
 * 루틴 커밋 엔티티 (Git의 Commit 개념)
 */
@Entity(
    tableName = "routine_commits",
    foreignKeys = [
        ForeignKey(
            entity = RoutineRepository::class,
            parentColumns = ["id"],
            childColumns = ["repositoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class RoutineCommit(
    @PrimaryKey val hash: String = UUID.randomUUID().toString().substring(0, 8),
    val repositoryId: String,
    val parentHash: String?, // 이전 커밋 해시
    val message: String, // 커밋 메시지 (예: "스쿼트 증량", "휴식기 조정")
    val timestamp: Long = System.currentTimeMillis(),
    val snapshotJson: String // 해당 시점의 루틴 전체 상태 (JSON 포맷 - LLM 연동 용이)
)

/**
 * 운동 항목 데이터 모델 (JSON 스냅샷 내부용)
 */
data class Exercise(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val sets: Int,
    val reps: Int,
    val weight: Float,
    val unit: String = "kg"
)
