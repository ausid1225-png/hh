package com.example.content

enum class AthkarCategoryId(
    val routeKey: String,
    val titleAr: String,
    val subtitleAr: String,
    val timeWindowAr: String
) {
    MORNING(
        routeKey = "morning",
        titleAr = "أذكار الصباح",
        subtitleAr = "حصن المسلم مع إشراقة الفجر",
        timeWindowAr = "من الفجر إلى الضحى"
    ),
    EVENING(
        routeKey = "evening",
        titleAr = "أذكار المساء",
        subtitleAr = "طمأنينة القلب عند الغروب",
        timeWindowAr = "من العصر إلى الليل"
    ),
    AFTER_PRAYER(
        routeKey = "after_prayer",
        titleAr = "أذكار بعد الصلاة",
        subtitleAr = "الأذكار المأثورة دبر الصلوات المكتوبة",
        timeWindowAr = "بعد كل صلاة مفروضة"
    ),
    SLEEP(
        routeKey = "sleep",
        titleAr = "أذكار النوم",
        subtitleAr = "سكينة وحفظ قبل المنام",
        timeWindowAr = "عند إرادة النوم"
    );

    companion object {
        fun fromRouteKey(key: String?): AthkarCategoryId {
            return entries.firstOrNull { it.routeKey == key } ?: MORNING
        }
    }
}

data class ThikrItem(
    val id: String,
    val categoryId: AthkarCategoryId,
    val title: String,
    val arabicText: String,
    val targetCount: Int,
    val reference: String,
    val virtue: String
)

data class TasbeehPreset(
    val id: String,
    val phrase: String,
    val subtitle: String,
    val defaultTarget: Int,
    val reference: String
)
