# World Flags — مود أعلام الدول (Fabric)

مود لـ Minecraft 1.21.11 (Fabric) يضيف **15 بلوكاً ثلاثي الأبعاد كاملاً** (مثل أي بلوك عادي في اللعبة — ليست بلوكات رقيقة شفافة مثل اللافتات)، كل واحد منها يحمل علم دولة مختلفة مطبوعاً على **الأوجه الستة** بالكامل. جميع البلوكات مجمّعة في تبويب خاص باسم **"World Flags"** في وضع الإبداعي (Creative).

## الدول الخمس عشرة
إسبانيا، الجزائر، البرتغال، فرنسا، اليمن، إيران، روسيا، الصين، هولندا، ألمانيا، إنكلترا، المكسيك، بلجيكا، مصر، العراق.

## بنية المشروع
```
src/main/java/com/msmrmj/flagmod/
  FlagMod.java        → نقطة دخول المود + تبويب الإبداعي الخاص بالأعلام
  block/ModBlocks.java → تسجيل البلوكات الـ15
src/main/resources/
  fabric.mod.json
  assets/flagmod/
    blockstates/        → ملف لكل بلوك
    models/block/       → موديل cube_all (نفس الصورة على كل الأوجه)
    models/item/        → يرث من موديل البلوك
    textures/block/      → صور الأعلام (معالجة لتصبح مربّعة 64×64)
    lang/en_us.json, ar_sa.json
  data/flagmod/loot_table/blocks/ → كل بلوك يسقط نفسه عند كسره
```

## تنبيه مهم بخصوص البناء (Build)
كتبتُ كل الكود والموارد كاملةً، لكن بيئة التنفيذ التي أعمل بها هنا **ممنوعة من الوصول إلى خوادم Maven/Fabric/Gradle** (حسابك الحالي على الخطة المجانية يسمح فقط بمدراء الحزم مثل npm/pip)، لذلك لم أستطع تشغيل `gradle build` فعلياً هنا لإنتاج ملف `.jar` جاهز وتجربته. لحل هذا تركت لك طريقتين:

### الطريقة 1 (الأسهل): GitHub Actions يبني الـ jar تلقائياً
أضفتُ ملف `.github/workflows/build.yml`. بعد رفع هذا المستودع (تم بالفعل)، اذهب إلى تبويب **Actions** في مستودعك على GitHub، ستجد أن البناء بدأ تلقائياً. عند اكتماله بنجاح، ستجد ملف **flagmod.jar** جاهزاً للتحميل من قسم **Artifacts** في نفس الصفحة — ضعه في مجلد `mods` داخل Fabric Loader.

### الطريقة 2: البناء على جهازك
```
git clone https://github.com/msmrmj6-crypto/flag.git
cd flag
gradle build     # أو ./gradlew build إذا أنشأت wrapper بـ: gradle wrapper
```
يتطلب ذلك جافا 21 واتصال إنترنت عادي (لتحميل Minecraft و Fabric API تلقائياً).

### إن ظهر خطأ "plugin not found" أو نسخة غير موجودة
رقم إصدار إضافة Loom في `build.gradle` (`fabric-loom`) مكتوب بأفضل تقدير لدي لأني لا أستطيع الوصول لموقع Fabric من هنا للتأكد من الرقم الأحدث تماماً وقت بنائك. إن رفض Gradle الرقم، افتح https://fabricmc.net/develop/ أو https://github.com/FabricMC/fabric-loom/releases وضع الرقم الظاهر هناك مكان `1.9-SNAPSHOT` في أول سطر بالملف — سطر واحد فقط يحتاج تعديل. باقي القيم (Fabric Loader، إصدار اللعبة، Fabric API) مثبّتة من صفحة Fabric الرسمية لإصدار 1.21.11 أو تُجلب تلقائياً (`+`).

## إضافة المزيد من الأعلام لاحقاً
لإضافة علم جديد: ضع صورته في `src/main/resources/assets/flagmod/textures/block/flag_xxx.png` (مربعة الأبعاد)، ثم انسخ وعدّل أي ملف من `blockstates` و`models/block` و`models/item` وغيّر الاسم، وأضف سطراً في `ModBlocks.java` وفي ملفي اللغة.
