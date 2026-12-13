# Umid builds

Ko‘chmas mulk e’lonlari ilovasi (Kotlin + Jetpack Compose). Barcha matnlar o‘zbekcha.

Ekranlar: ochilish animatsiyasi, telefon raqam bilan ro‘yxatdan o‘tish, SMS kod bilan tasdiqlash,
e’lonlar bo‘limi (yuqori o‘ng burchakda profil ikonkasi), e’lon tafsiloti, sozlamalar
(pastda "Maxfiylik" va "Chiqish").

## APK olish (GitHub orqali)
1. Shu papkadagi hamma narsani (`.github` papkasi bilan) GitHub repozitoriyga yuklang.
2. Repozitoriyda Actions > "Build APK" ishi avtomatik ishga tushadi (5-8 daqiqa).
3. Tugagach, asosiy sahifadagi Releases bo‘limidan `app-debug.apk` ni yuklab oling.

## Demo rejim haqida
- SMS kod haqiqatda yuborilmaydi: kod ilovaning o‘zida hosil qilinadi va "SMS" ko‘rinishi simulyatsiya qilinadi.
  Haqiqiy SMS uchun server / SMS xizmati kerak (`newCode()` va `OtpScreen.kt` ni almashtirish kerak).
- E’lonlar `Models.kt` dagi namuna ma’lumotlar. Rasmlar oddiy chizmalar.
