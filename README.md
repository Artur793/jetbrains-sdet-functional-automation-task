# JetBrains SDET Functional Automation Task

This project contains an integration UI test for IntelliJ IDEA using JetBrains IDE Starter and Driver.

## Test Scenario

The main test verifies the following flow:

1. Start IntelliJ IDEA Community.
2. Open a public GitHub project.
3. Open Settings.
4. Navigate to `Version Control > Changelists`.
5. Enable `Create changelists automatically`.
6. Assert that the checkbox is selected.
7. Click `OK`.

The implementation is in:

```text
src/test/kotlin/ChangelistsSettingsTest.kt
```

A smaller IDE launch smoke test is also included:

```text
src/test/kotlin/IdeLaunchSmokeTest.kt
```

## Technologies

- Kotlin
- Gradle
- JUnit 5
- JetBrains IDE Starter
- JetBrains Driver SDK
- IntelliJ IDEA Community `2025.2.6.2`

The sample project used by the tests is:

```text
https://github.com/jitpack/gradle-simple
```

It is pinned to commit:

```text
abbeb794eb3ae7d9926f5bd7de58477abcbaa906
```

## Prerequisites

- Internet access on the first run
- Gradle wrapper from this repository
- Java toolchain download enabled in Gradle

The project uses:

```kotlin
jvmToolchain(25)
```

Gradle will download the required JDK automatically if it is not available locally.

## Running The Main Test

On Windows:

```powershell
.\gradlew.bat test --tests ChangelistsSettingsTest
```

On macOS/Linux:

```bash
./gradlew test --tests ChangelistsSettingsTest
```

The first run may take longer because the IDE and test project are downloaded and cached.

## Running All Tests

On Windows:

```powershell
.\gradlew.bat test
```

On macOS/Linux:

```bash
./gradlew test
```

## Notes

The Starter/Driver dependencies are pinned to build `252.28539.54`, matching the IntelliJ IDEA Community build used by the test. This avoids compatibility issues between the Driver libraries and the IDE-side performance testing plugin.

The opened sample project is used only as a project context for the IDE UI test. The test does not require the sample project to build successfully.
