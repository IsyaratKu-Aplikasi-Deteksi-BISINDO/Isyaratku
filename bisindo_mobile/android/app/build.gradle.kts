plugins {
    id("com.android.application")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.bisindo_mobile"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.example.bisindo_mobile"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        // Uses the version code from pubspec.yaml. When using split APKs, 1000 * ABI_VERSION
        // is added automatically by Flutter. (https://developer.android.com/studio/build/configure-apk-splits#configure-APK-versions)
        // You can force using the value of versionCode by specifying the `-P force-version-code-ignoring-abi=true`
        // flag during build.
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")

            // R8 minification dan resource shrinking dimatikan untuk build release.
            //
            // Flutter Gradle Plugin menyalakan keduanya secara default
            // (FlutterPlugin.kt: releaseBuildType.isMinifyEnabled = true), sehingga
            // nama kelas, method, dan field di-obfuscate/di-strip oleh R8. Akibatnya
            // bagian yang diakses secara reflektif atau lewat JNI gagal saat runtime
            // dan aplikasi force close ketika "Mulai Deteksi" ditekan:
            //   - MediaPipe Holistic (tasks-vision) memanggil API native lewat JNI
            //     berdasarkan nama kelas dan field, mis. field protobuf "platform_".
            //   - Callback/objek Kotlin (MainActivity, executor, lambda) dipanggil
            //     balik dari native dan dari thread inference.
            //   - CameraX memakai ServiceLoader/refleksi untuk memuat implementasi
            //     kamera pada perangkat tertentu.
            //
            // Karena nilai di bawah ini ditulis di script build, nilainya menimpa
            // (override) nilai true yang dipasang plugin saat apply().
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}
dependencies {
    implementation("com.google.mediapipe:tasks-vision:1.1.0")
}