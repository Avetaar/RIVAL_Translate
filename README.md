# RIVAL_Translate — مترجم رايفل

> Developer: **Avetaar** — Telegram: **@Avetaar** — Official Channel: **https://t.me/RivalStudio** — Team-Rights: Rival

مترجم يعمل محليًا على جهازك: ينزّل المستخدم حزم اللغات التي يختارها، ثم يترجم بين أي لغتين منزّلتين دون إنترنت ودون مفتاح API.

**الإصدار:** 0.0.1

## التنزيل

- **APK (0.0.1):** [RIVAL_Translate-0.0.1.apk](https://github.com/Avetaar/RIVAL_Translate/releases/download/v0.0.1/RIVAL_Translate-0.0.1.apk)
- **الإصدارات:** https://github.com/Avetaar/RIVAL_Translate/releases

## المزايا

- ترجمة فورية أثناء الكتابة بين أي لغتين منزّلتين.
- شاشة حزم اللغات: تنزيل وحذف لكل لغة بمحض اختيار المستخدم.
- سجل ترجمات محلي ونسخ بلمسة.
- واجهة عربية RTL كاملة، مع وضع داكن ووضع فاتح.
- بلا حساب، بلا مفاتيح API، وبلا إرسال النص إلى أي خدمة.

## البناء

```bash
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

يحتاج Android SDK و Java 17. التطبيق: أندرويد 8+ (minSdk 26).

## الخطة

- `docs/RIVAL_Translate_PLAN.md`
