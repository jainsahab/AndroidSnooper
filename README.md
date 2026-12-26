# Android Snooper

[![Build Status](https://github.com/jainsahab/AndroidSnooper/actions/workflows/workflow.yml/badge.svg?branch=master)](https://github.com/jainsahab/AndroidSnooper/actions/workflows/workflow.yml)
[![codecov](https://codecov.io/gh/jainsahab/AndroidSnooper/branch/master/graph/badge.svg)](https://codecov.io/gh/jainsahab/AndroidSnooper)
[![Maven Central](https://img.shields.io/maven-central/v/com.github.jainsahab/Snooper.svg)](https://central.sonatype.com/artifact/com.github.jainsahab/Snooper)
[![API](https://img.shields.io/badge/API-21%2B-brightgreen.svg)](https://android-arsenal.com/api?level=21)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE.txt)

## Introduction
Android Snooper is a lightweight in-app debugging library for Android (inspired by iOS [FLEX](https://github.com/Flipboard/FLEX)). Simply shake your device while running a debug/QA build to inspect your app's **HTTP Network History** — view all intercepted HTTP requests, responses, headers, and errors, with JSON/XML formatting, search, clipboard copy, and log sharing (uses app-private `cacheDir` via `FileProvider` — no storage permissions required).

![Snooper](assets/snooper_demo.gif)

## Requirements
- Android **API 21+** (Android 5.0+)
- **AndroidX**
- **OkHttp 4.x** (when using `Snooper-Okhttp`)

## Integration
Add `mavenCentral()` to your repositories and include the full artifacts in `debugImplementation` and the `-No-Op` stubs in `releaseImplementation` so production builds ship zero debugging code:

### Gradle (Groovy)
```groovy
repositories {
    mavenCentral()
}

dependencies {
    // OkHttp interceptor + core UI (recommended)
    debugImplementation 'com.github.jainsahab:Snooper-Okhttp:2.0.0'
    releaseImplementation 'com.github.jainsahab:Snooper-Okhttp-No-Op:2.0.0'

    // Or core module only (when writing a custom HTTP client interceptor)
    // debugImplementation 'com.github.jainsahab:Snooper:2.0.0'
    // releaseImplementation 'com.github.jainsahab:Snooper-No-Op:2.0.0'
}
```

### Gradle (Kotlin DSL)
```kotlin
dependencies {
    debugImplementation("com.github.jainsahab:Snooper-Okhttp:2.0.0")
    releaseImplementation("com.github.jainsahab:Snooper-Okhttp-No-Op:2.0.0")
}
```

> **Warning:** Android Snooper records every HTTP call intercepted by it, including headers and payloads. Only include the real artifacts in **Debug or QA builds**, and always use the `-No-Op` artifacts for **Release/Production builds**.

## How to Use

### 1. Initialize in your `Application` class
```kotlin
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AndroidSnooper.init(this)
    }
}
```

### 2. Attach `SnooperInterceptor` to OkHttp
```kotlin
val okHttpClient = OkHttpClient.Builder()
    .addInterceptor(SnooperInterceptor())
    .build()
```

### 3. Custom HTTP Client (Core Module)
Using another HTTP client? Use the core `Snooper` module and record calls from your own interceptor:
```kotlin
val httpCall = HttpCall.Builder()
    .withUrl(requestUrl)
    .withMethod(requestMethod)
    .withPayload(requestBody)
    .withRequestHeaders(requestHeaders)
    .withResponseBody(responseBody)
    .withStatusCode(statusCode)
    .withStatusText(statusMessage)
    .withResponseHeaders(responseHeaders)
    .build()

AndroidSnooper.instance.record(httpCall)
```

Shake the device once to open Android Snooper, and shake again to close it.

## Contributing
Contributions are welcome! Feel free to fork the repository and open a Pull Request, or check the [Project Roadmap](https://github.com/jainsahab/AndroidSnooper/projects) and open Issues to pick up a task.

## Attributions
This library uses:
- Icons made by [Madebyoliver](http://www.flaticon.com/authors/madebyoliver), [Freepik](http://www.freepik.com), and [Gregor Cresnar](http://www.flaticon.com/authors/gregor-cresnar) from [www.flaticon.com](http://www.flaticon.com), licensed under [CC 3.0 BY](http://creativecommons.org/licenses/by/3.0/).

## License
```text
Copyright (C) 2017-2026 Prateek Jain

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

   http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
