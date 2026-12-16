# Android NDK Integration Starter

Clean, modern starter for integrating C/C++ native code into Android apps using the NDK, CMake, and JNI.

## What this contains

- Minimal working CMake + JNI example
- Modern Gradle (Kotlin DSL) configuration
- Notes on ABIs, STL, debugging, and common pitfalls
- Ready to drop into an Android Studio project

## Quick Start

1. Create a new Android project in Android Studio (Empty Activity is fine).
2. Copy the `cpp/` folder into `app/src/main/`.
3. Update your `app/build.gradle.kts` with the configuration shown below.
4. Call the native function from Kotlin/Java.

## Project Structure

```
app/
├── src/main/
│   ├── cpp/
│   │   ├── CMakeLists.txt
│   │   └── native-lib.cpp
│   └── java/.../MainActivity.kt
└── build.gradle.kts
```

## CMakeLists.txt

```cmake
cmake_minimum_required(VERSION 3.22.1)
project("ndkstarter")

add_library(ndkstarter SHARED
    native-lib.cpp
)

find_library(log-lib log)
target_link_libraries(ndkstarter ${log-lib})
```

## native-lib.cpp

```cpp
#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_example_ndkstarter_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string hello = "Hello from the NDK (C++)";
    return env->NewStringUTF(hello.c_str());
}
```

> **Important**: Replace `com_example_ndkstarter` with your actual package name (dots become underscores).

## app/build.gradle.kts (relevant parts)

```kotlin
android {
    namespace = "com.example.ndkstarter"
    // ...

    defaultConfig {
        // ...
        ndk {
            abiFilters += listOf("armeabi-v7a", "arm64-v8a")
        }
        externalNativeBuild {
            cmake {
                cppFlags += "-std=c++17"
            }
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }

    ndkVersion = "26.1.10909125" // pin a stable NDK version
}
```

## Kotlin side

```kotlin
class MainActivity : AppCompatActivity() {
    external fun stringFromJNI(): String

    companion object {
        init {
            System.loadLibrary("ndkstarter")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ...
        val message = stringFromJNI()
        // use message
    }
}
```

## Key Notes

- Prefer **CMake** over the older ndk-build.
- Always pin `ndkVersion`.
- Ship only the ABIs you need (arm64-v8a is required on modern devices).
- Use `c++_shared` STL when linking multiple native libraries.
- Release builds strip symbols — keep unstripped copies for crash analysis.
- Newer devices expect 16 KB page size alignment (current NDKs handle this).

## Common Pitfalls

- JNI function name must exactly match `Java_<package>_<Class>_<method>` (package dots → underscores).
- Forgot `System.loadLibrary` → UnsatisfiedLinkError.
- Wrong ABI filters → library not found on device.
- Mixing CMake and ndk-build in the same module causes pain.

## Next Steps / Extensions

- Add more source files to CMakeLists.txt
- Link third-party libraries (OpenCV, FFmpeg, etc.)
- Create a standalone native executable instead of a shared library
- Package as a Magisk / NetHunter module (separate concern from the NDK itself)

---

Educational starter only. Use responsibly on devices and systems you own and control.
