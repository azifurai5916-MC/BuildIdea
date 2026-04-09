package com.example.buildidea

class IdeaGenerator {
    private val genres = listOf(
        "ファンタジー", "スチームパンク", "和風", "洋風", "現代風", "未来風", "中華風",
        "造形（人）", "造形（物）", "造形（生き物）"
    )

    private val standardTypes = listOf("家", "城", "倉庫", "教会", "店")
    private val humanTypes = listOf("鯖民", "芸能人", "オリジナル")
    private val objectTypes = listOf("乗り物", "家具", "インフラ整備")
    private val creatureTypes = listOf("犬", "猫", "鳥", "ライオン", "ゾウ", "キリン", "ゴリラ", "猿", "ペガサス", "グリフォン")

    fun generate(): Pair<String, String> {
        val genre = genres.random()
        val type = when (genre) {
            "造形（人）" -> humanTypes.random()
            "造形（物）" -> objectTypes.random()
            "造形（生き物）" -> creatureTypes.random()
            else -> standardTypes.random()
        }
        return Pair(genre, type)
    }
}
