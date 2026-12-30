# RIVAL_Translate — مترجم رايفل (مشروع فريق Rival)

مترجم محلي يعمل دون إنترنت مع حزم لغات ينزّلها المستخدم

**الإصدار:** 0.0.1
**النوع:** android
**الخصوصية:** مشروع عام (public) لفريق Rival — يُنشر بأمر أفيتار.

## البناء والتشغيل

```bash
./gradlew assembleDebug        # يُخرج APK في app/build/outputs/apk/debug/
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

> يحتاج Android SDK + Java 17. التطبيق: أندرويد 8+ (minSdk 26). الترجمة محلية بعد تنزيل حزمة اللغة من داخل التطبيق.

## الخطة
- `docs/RIVAL_Translate_PLAN.md` — الخطة الكاملة (المحرّك، الشاشات، الألوان، المراحل).

## الإصدارات

- يبدأ كل مشروع من **0.0.1** حسب نظام إصدارات فريق Rival.
- `0.0.x` إصلاحات، `0.y.0` ميزات؛ الترقيم الكبير لاحقًا وبأمر المستخدم فقط.
- لرفع الإصدار: `python tools/bump_version.py patch|minor|major [--message "..."]`.

## الهوية

- Project Developer: Avetaar — Telegram: @Avetaar
- Official Channel: https://t.me/RivalStudio
- Team-Rights: Rival
