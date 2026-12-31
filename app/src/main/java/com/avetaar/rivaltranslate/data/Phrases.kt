// © Rival — Avetaar | Developer: Avetaar | Telegram: @Avetaar | Team-Rights: Rival
// Official Channel: https://t.me/RivalStudio
package com.avetaar.rivaltranslate.data

data class PhraseCategory(
    val titleAr: String,
    val titleEn: String,
    val phrases: List<String>,
)

object Phrases {
    val categories: List<PhraseCategory> = listOf(
        PhraseCategory(
            titleAr = "تحية",
            titleEn = "Greetings",
            phrases = listOf(
                "مرحبًا، كيف حالك؟",
                "صباح الخير",
                "مساء الخير",
                "شكرًا جزيلًا",
                "من فضلك",
                "إلى اللقاء",
                "عذرًا، لم أفهم",
                "هل تتحدث الإنجليزية؟",
            ),
        ),
        PhraseCategory(
            titleAr = "سفر",
            titleEn = "Travel",
            phrases = listOf(
                "أين المحطة؟",
                "كم سعر التذكرة؟",
                "أريد الذهاب إلى المطار",
                "متأخر",
                "هل هذا الطريق صحيح؟",
                "أحتاج سيارة أجرة",
                "أين الفندق؟",
                "فعّل الخريطة لخدمة الجوال",
            ),
        ),
        PhraseCategory(
            titleAr = "مطعم",
            titleEn = "Food",
            phrases = listOf(
                "طاولة لشخصين، من فضلك",
                "ما هو الطبق المشهور؟",
                "أريد قائمة الطعام",
                "بدون حار",
                "الحساب من فضلك",
                "هذا الطعام لذيذ",
                "أين الحمام؟",
                "ماء، من فضلك",
            ),
        ),
        PhraseCategory(
            titleAr = "طوارئ",
            titleEn = "Emergency",
            phrases = listOf(
                "ساعدني، من فضلك",
                "اتصل بالإسعاف",
                "أين المستشفى؟",
                "لقد فقدت جواز سفري",
                "أحتاج شرطة",
                "أنا مريض",
                "أين أقرب صيدلية؟",
                "هل هناك مترجم؟",
            ),
        ),
    )

    val all: List<String> = categories.flatMap { it.phrases }
}
