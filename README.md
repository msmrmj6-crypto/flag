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
كتبتُ كل الكود والموارد كاملةً، وأرقام الإصدارات في `gradle.properties` (Minecraft 1.21.11، Fabric Loader 0.20.1، Fabric API 0.141.7+1.21.11، إضافة Loom) منسوخة بالضبط من مستودع Fabric الرسمي `fabric-example-mod` (فرع `1.21.11`) — وليست تخمينًا. لكن بيئة التنفيذ التي أعمل بها هنا **ممنوعة من الوصول إلى خوادم Maven/Fabric/Gradle** (حسابك الحالي على الخطة المجانية يسمح فقط بمدراء الحزم مثل npm/pip)، لذلك لم أستطع تشغيل `gradle build` فعلياً هنا لإنتاج ملف `.jar` وتجربته بنفسي قبل تسليمه. لحل هذا تركت لك طريقتين:

### الطريقة 1 (الأسهل): GitHub Actions يبني الـ jar تلقائياً
أضفتُ ملف `.github/workflows/build.yml`. بعد رفع هذا المستودع (تم بالفعل)، اذهب إلى تبويب **Actions** في مستودعك على GitHub، ستجد أن البناء بدأ تلقائياً. عند اكتماله بنجاح، ستجد ملف **flagmod.jar** جاهزاً للتحميل من قسم **Artifacts** في نفس الصفحة — ضعه في مجلد `mods` داخل Fabric Loader.

### الطريقة 2: البناء على جهازك
```
git clone https://github.com/msmrmj6-crypto/flag.git
cd flag
gradle build     # أو ./gradlew build إذا أنشأت wrapper بـ: gradle wrapper
```
يتطلب ذلك **جافا 25** لتشغيل Gradle/Loom نفسه (أما كود المود المُترجَم فيبقى متوافقاً مع جافا 21 وهو ما يشغّل Minecraft 1.21.11 فعلياً) + اتصال إنترنت عادي (لتحميل Minecraft و Fabric API تلقائياً).

### إن ظهر خطأ "plugin not found" أو نسخة غير موجودة لاحقاً
إذا بنيت المشروع بعد مرور وقت طويل وتغيّرت الإصدارات الموصى بها من Fabric، راجع فرع `1.21.11` في https://github.com/FabricMC/fabric-example-mod وحدّث القيم في `gradle.properties` لتطابقه (أو راجع https://fabricmc.net/develop/ لإصدار Minecraft الذي تستخدمه).

## إضافة المزيد من الأعلام لاحقاً
لإضافة علم جديد: ضع صورته في `src/main/resources/assets/flagmod/textures/block/flag_xxx.png` (مربعة الأبعاد)، ثم انسخ وعدّل أي ملف من `blockstates` و`models/block` و`models/item` وغيّر الاسم، وأضف سطراً في `ModBlocks.java` وفي ملفي اللغة.
