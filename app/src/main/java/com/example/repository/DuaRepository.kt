package com.example.repository

import com.example.domain.model.Dua
import com.example.domain.model.IslamicSupplications
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.Locale

class DuaRepository {

    fun getDuasByQuery(query: String): List<Dua> {
        val all = IslamicSupplications.dailyDuas
        return if (query.isBlank()) {
            all
        } else {
            all.filter { 
                it.title.contains(query, ignoreCase = true) || 
                it.category.contains(query, ignoreCase = true) ||
                it.translation.contains(query, ignoreCase = true)
            }
        }
    }

    fun getCategories(): List<String> {
        return IslamicSupplications.dailyDuas.map { it.category }.distinct()
    }

    fun getDuasByCategory(category: String): List<Dua> {
        return IslamicSupplications.dailyDuas.filter { it.category.equals(category, ignoreCase = true) }
    }
}
