# Aturan R8/ProGuard untuk build release IsyaratKu.
#
# File ini otomatis dipakai oleh Flutter Gradle Plugin saat build release
# (lihat FlutterPlugin.kt: releaseBuildType.isMinifyEnabled = true dan
# proguardFiles.add(<projectDir>/proguard-rules.pro) jika file ini ada),
# jadi tidak perlu menambahkan proguardFiles manual di build.gradle.kts.
#
# Latar belakang masalah:
# MediaPipe (tasks-vision) mengakses field Protobuf secara reflektif memakai
# nama aslinya (contoh: "platform_"). Tanpa aturan di bawah, R8 mode full
# me-rename/menghapus field tersebut sehingga muncul error runtime:
#   PlatformException(MEDIAPIPE_INIT_ERROR,
#     Field platform_ for pg0 not found. Known fields are [...])
# Karena itu seluruh kelas MediaPipe dan Protobuf harus dipertahankan.

# ---------------------------------------------------------------------------
# MediaPipe: jangan di-shrink, jangan di-obfuscate, jangan dioptimasi.
# Kelas MediaPipe juga dipanggil dari native (JNI) berdasarkan nama, sehingga
# nama kelas, method, dan field wajib tetap utuh.
# ---------------------------------------------------------------------------
-keep class com.google.mediapipe.** { *; }
-dontwarn com.google.mediapipe.**

# ---------------------------------------------------------------------------
# Protobuf: GeneratedMessageLite memakai refleksi untuk membaca field
# (Field platform_, Field name_, Field value_, dst). Nama field wajib
# dipertahankan agar lookup reflektif tidak gagal.
# ---------------------------------------------------------------------------
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite {
    <fields>;
}
-keep class com.google.protobuf.** { *; }
-dontwarn com.google.protobuf.**
