# Gradle / Android Studio Setup Notes

## Recommended app/build.gradle.kts fragment

```kotlin
android {
    namespace = "com.example.ndkstarter"

    defaultConfig {
        applicationId = "com.example.ndkstarter"
        minSdk = 24
        targetSdk = 34

        ndk {
            abiFilters += listOf("armeabi-v7a", "arm64-v8a")
        }

        externalNativeBuild {
            cmake {
                cppFlags += "-std=c++17"
                arguments += listOf("-DANDROID_STL=c++_shared")
            }
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }

    // Pin a specific NDK version for reproducible builds
    ndkVersion = "26.1.10909125"
}
```

## Packaging for Magisk / NetHunter

The NDK produces the `.so` (or a standalone binary).  
Turning that into a Magisk module or NetHunter package is a separate packaging step:

- Magisk module needs `module.prop`, `service.sh` / `post-fs-data.sh`, and the binary placed in the correct path.
- NetHunter tools usually live inside the chroot or as custom modules.

The NDK itself does not grant root. The process privilege is determined by how the binary is executed (normal app vs. su / Magisk context).
