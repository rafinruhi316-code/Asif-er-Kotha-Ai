# Asif er Kotha Ai — Android Voice Keyboard

এটি Android Studio-তে খোলার জন্য একটি প্রাথমিক Kotlin প্রজেক্ট। এতে রয়েছে:
- Android Input Method (কিবোর্ড) সার্ভিস
- বাংলা ও English voice recognition ভাষা বদলানোর বাটন
- কথাকে সক্রিয় অ্যাপের লেখার ঘরে বসানো
- সাধারণ অক্ষর/সংখ্যা/যতিচিহ্নের কিছু কিবোর্ড বাটন
- মাইক্রোফোন পারমিশন ও কিবোর্ড চালু করার নির্দেশনাসহ অ্যাপ স্ক্রিন

## APK তৈরি
1. কম্পিউটারে Android Studio (Koala বা পরের সংস্করণ) ইনস্টল করুন।
2. এই ফোল্ডারটি Android Studio-তে Open করুন।
3. Gradle Sync সম্পন্ন করুন।
4. Build → Build Bundle(s) / APK(s) → Build APK(s) নির্বাচন করুন।
5. ফোনে APK ইনস্টল করে অ্যাপ খুলুন; মাইক্রোফোন অনুমতি দিন।
6. অ্যাপের “কিবোর্ড চালু / নির্বাচন করুন” চাপুন। Android Settings-এ Asif er Kotha Ai চালু করে ডিফল্ট কিবোর্ড হিসেবে নির্বাচন করুন।

## সীমাবদ্ধতা
- এই প্রাথমিক সংস্করণে speech-to-text Android-এর ডিভাইস/Google speech recognition সেবার ওপর নির্ভরশীল; ভাষা ও নেটওয়ার্ক সাপোর্ট ফোনভেদে আলাদা হতে পারে।
- উন্নত AI বানান সংশোধন, বাক্য পুনর্লিখন, ক্লাউড ট্রান্সক্রিপশন এবং Windows সংস্করণ এখনো যুক্ত করা হয়নি।
- এই পরিবেশে Android SDK/Gradle build চালিয়ে APK যাচাই করা হয়নি; তাই এটি source project, প্রস্তুত-ইনস্টল APK নয়।

## শুধু Android ফোন দিয়ে APK বানানোর উপায়
১. ZIP ফাইলটি Extract করুন।
২. GitHub-এ একটি account খুলে New repository তৈরি করুন (Public বা Private)।
৩. Extract করা `AsifErKothaAi` ফোল্ডারের ভেতরের সব ফাইল GitHub repository-তে upload করুন; `.github/workflows/android-apk.yml` ফাইলটিও থাকতে হবে।
৪. GitHub repository-র Actions tab খুলুন। `Build Android APK` workflow চালু/Run workflow করুন।
৫. Build সফল হলে workflow run-এর নিচের Artifacts থেকে `Asif-er-Kotha-Ai-debug-apk` ডাউনলোড করুন। ZIP extract করে `app-debug.apk` ফোনে install করুন। Android চাইলে “Install unknown apps” অনুমতি দিতে হবে।

নোট: এটি একটি প্রাথমিক voice-keyboard prototype। Speech recognition-এর জন্য ফোনে Google বা অন্য speech recognition service থাকতে হবে।
