package kr.hose.dailypower.data

import android.content.Context
import kr.hose.dailypower.util.DataFormatter
import java.util.*

/**
 * 깃 스타일 루틴 관리 엔진
 * 호세, 이 녀석이 모든 버전 관리를 책임지는 원자로 같은 놈이야.
 */
class RoutineManager(private val dao: RoutineDao) {

    /**
     * 현재 상태를 새로운 커밋으로 생성 (Git Commit)
     */
    suspend fun commit(repositoryId: String, message: String, exercises: List<Exercise>) {
        val snapshot = DataFormatter.toJson(exercises)
        
        // 새로운 커밋 생성
        val newCommit = RoutineCommit(
            repositoryId = repositoryId,
            parentHash = getHeadHash(repositoryId),
            message = message,
            snapshotJson = snapshot
        )
        
        dao.insertCommit(newCommit)
        
        // 레포지토리의 HEAD 업데이트
        // (실제 프로젝트에선 repository 객체를 가져와서 업데이트해야 함)
    }

    private suspend fun getHeadHash(repositoryId: String): String? {
        // 실제 구현에선 DB에서 최신 커밋 가져오기
        return null 
    }

    /**
     * 외부 LLM 연동을 위한 JSON 데이터 추출
     * "야 Grok, 내 루틴 분석해줘" 할 때 쓰임.
     */
    fun exportLatestStateJson(exercises: List<Exercise>): String {
        return DataFormatter.toJson(exercises)
    }
}
