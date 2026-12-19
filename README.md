# CR Guard

رابط فارسی با JavaScript و Capacitor 7 ساخته شده است. برنامه روی گوشی سرور لازم ندارد. برای تغییر صفحه فقط فایل‌های www را ویرایش کنید.

## بیلد بدون نصب ابزار اندروید

۱. یک مخزن خالی در GitHub ایجاد کنید. ZIP را استخراج کنید و محتوای پوشه CRGuard را با GitHub Desktop یا Git به ریشه مخزن بفرستید. وجود پوشه مخفی .github و فایل android/gradle/wrapper/gradle-wrapper.jar را بررسی کنید. خود ZIP را آپلود نکنید.

۲. در Actions اجرای Build CR Guard APK را باز کنید. پس از موفقیت از Artifacts فایل CR-Guard-debug را بگیرید و استخراج کنید.

۳. app-debug.apk را روی گوشی باز کنید و در صورت درخواست، نصب از منبع مورد اعتماد خود را مجاز کنید. بیلدهای موقت GitHub ممکن است کلید امضای متفاوت داشته باشند و برای نصب نسخه بعدی نیاز به حذف نسخه قبلی باشد.

## بیلد روی ویندوز

Node.js 22، JDK 21 و Android SDK شامل Platform 35 و Build Tools 35.0.0 را نصب کنید. JAVA_HOME و ANDROID_HOME را روی مسیرهای نصب تنظیم کنید. در پوشه دارای package.json اجرا کنید.

```powershell
npm ci
npm test
npm run apk
```

خروجی در android/app/build/outputs/apk/debug/app-debug.apk قرار می‌گیرد. اولین بیلد اینترنت لازم دارد. پس از ویرایش فایل‌های www دوباره npm run apk را اجرا کنید.

## Android Studio

پس از npm ci دستور npm run studio را اجرا کنید. پس از همگام‌سازی Gradle، از منوی Build گزینه ساخت APK را با نوع debug انتخاب کنید. اگر برنامه خودکار باز نشد پوشه android را باز کنید.

## ساختار

- www/index.html متن و چیدمان
- www/style.css رنگ‌ها و ظاهر
- www/app.js وضعیت و کنترل دکمه‌ها
- capacitor.config.json تنظیمات برنامه
- package.json و package-lock.json وابستگی‌ها
- test.cjs تست شبیه‌سازی منطق JavaScript
- build.cjs اجرای Gradle
- .github/workflows/build-apk.yml ساخت خودکار
- android/ پروژه Gradle و Wrapper
- android/app/src/main/AndroidManifest.xml مجوزها و queries
- android/app/src/main/java/ir/shayan/crguard/ شامل MainActivity.java و GuardPlugin.java برای رابط اندروید

## محدودیت

بررسی فقط شبکه پیش‌فرض قابل مشاهده برای CR Guard را می‌سنجد. اگر v2rayNG فقط بازی را پوشش دهد، ممکن است پیام قرمز ببینید. وضعیت سبز هم مسیر بازی و IP ثابت را تضمین نمی‌کند. پس از تیک دستی حتی در وضعیت قرمز ورود ممکن است. تغییر وضعیت تشخیص داده‌شده تیک را پاک می‌کند. پس از ورود، برنامه بسته می‌شود و قطع VPN را کنترل نمی‌کند. برای استفاده، میان‌بر CR Guard را به‌جای میان‌بر بازی روی صفحه اصلی بگذارید. باز کردن مستقیم بازی همچنان ممکن است.
