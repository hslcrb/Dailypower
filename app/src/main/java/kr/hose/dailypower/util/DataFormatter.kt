package kr.hose.dailypower.util

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kr.hose.dailypower.data.Exercise

/**
 * LLM 및 외부 앱과의 데이터 호환성을 위한 유틸리티
 */
object DataFormatter {
    private val gson = Gson()

    fun toJson(exercises: List<Exercise>): String {
        return gson.toJson(exercises)
    }

    fun fromJson(json: String): List<Exercise> {
        val type = object : TypeToken<List<Exercise>>() {}.type
        return gson.fromJson(json, type)
    }
}
