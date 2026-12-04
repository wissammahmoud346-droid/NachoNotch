# Nacho Notch Fork

هذا **فورك مستقل** للمشروع الأصلي [zacharee/NachoNotch](https://github.com/zacharee/NachoNotch)، مع الاحتفاظ بترخيص MIT ونسبة العمل الأصلي إلى مطوّره. المستودع: [wissammahmoud346-droid/NachoNotch](https://github.com/wissammahmoud346-droid/NachoNotch).

## تنزيل APK

بعد نجاح GitHub Actions يُنشر APK تجريبي هنا:

- [أحدث إصدار Nacho Notch Fork](https://github.com/wissammahmoud346-droid/NachoNotch/releases/latest)
- [تنزيل أحدث APK مباشرة](https://github.com/wissammahmoud346-droid/NachoNotch/releases/latest/download/NachoNotch-Fork-v48-debug.apk)
- [مصدر التطبيق](https://github.com/wissammahmoud346-droid/NachoNotch/tree/master/app/src/main)

APK Debug للتثبيت اليدوي والاختبار، وليس إصدارًا موقّعًا للنشر على Google Play. قد يلزم إزالة النسخة الأصلية أولًا إذا تعارضت مع توقيع أو رقم حزمة مختلف.

## التغييرات في فورك 48

- إضافة إعداد اختياري وتجريبي لمحاولة إظهار الشريط الأسود في التطبيقات العادية التي تخفي شريط الحالة. الإعداد معطّل افتراضيًا، وقد يحجب محتوى التطبيق.
- الإبقاء على محاولة استعادة حالة التشغيل بعد إعادة التشغيل أو تحديث التطبيق، شريطة بقاء إذن التراكب وسماح Android وواجهة الشركة المصنّعة بتشغيل الخدمة.
- إزالة Bugsnag وإيقاف إرسال بيانات الأعطال إلى خدمة المشروع الأصلي؛ السجل محلي في نسخة Debug فقط.
- تحديث شروط الاستخدام لتوضيح الخصوصية والحدود التقنية.

## حد مهم: شاشة القفل و"كل مكان"

لا يستطيع تطبيق Android عادي ضمان ظهور نافذة فوق شاشة القفل الآمنة أو واجهات النظام/التطبيقات الحساسة التي تمنع التراكبات. لذلك **شاشة القفل غير مدعومة** في هذا الفورك. كما لا يوجد ضمان للعمل في كل التطبيقات أو أوضاع ملء الشاشة؛ قد يحجب النظام التراكب. خيار ملء الشاشة تجربة محدودة للتطبيقات العادية، وليس تجاوزًا للحماية. لا يستخدم التطبيق Root أو ADB.

بعد الإقلاع، الاستعادة best-effort فقط: قد تمنع سياسات Android أو Samsung One UI تشغيل خدمة الخلفية أو تتطلب فتح التطبيق وضبط السماح بنشاط الخلفية. لا يضمن التشغيل قبل أول فتح للقفل. التفاصيل في [شروط الاستخدام](app/src/main/assets/Terms.md).

## البناء

المشروع Kotlin Android Native، `compileSdk 36` وJava 21:

```bash
./gradlew --no-daemon clean assembleDebug
```

المخرج: `app/build/outputs/apk/debug/app-debug.apk`.
