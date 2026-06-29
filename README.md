# AGY Terminal Launcher - IntelliJ IDEA Plugin

English | [中文文档](README_zh.md)

This is a productivity plugin specially designed for IntelliJ IDEA. It provides quick access icons in the IDEA toolbar, navigation bar, and context menus. With just one click, it opens the built-in terminal and automatically executes the specified AGY command-line tool (executes `agy` by default).

---

## 🌟 Features

1. **One-Click Terminal Launch**: Integrated quick-access entries in the top Main Toolbar, NavBar Toolbar, Right Main Toolbar, context menu, and `Tools` menu. Click to directly open the embedded terminal and automatically execute the configured command.
2. **Visual Settings Interface**: Dedicated configuration page in IDEA Settings (`Settings` -> `Tools` -> `AGY Terminal Launcher`).
3. **Customizable Commands**: Default launch command is `agy`. Users can easily customize it to run other commands or append arguments (e.g., `agy --verbose`).

---

## 📁 Project Structure

```text
.
├── build.gradle.kts                   # Gradle build script and IntelliJ SDK plugin configuration
├── settings.gradle.kts                # Gradle project name and module settings
├── gradle.properties                  # Project properties, plugin version, and SDK version definitions
└── src
    └── main
        ├── kotlin/com/ilia/agyplugin
        │   ├── AgyIcons.kt                    # Plugin icon resource loader
        │   ├── action
        │   │   └── AgyOpenTerminalAction.kt   # Action logic triggered by clicking icons (launches terminal & sends command)
        │   └── settings
        │       ├── AgySettingsConfigurable.kt # Settings UI component and configuration logic
        │       └── AgySettingsState.kt        # Plugin settings persistent storage (XML)
        └── resources
            ├── META-INF
            │   └── plugin.xml                 # Core plugin manifest file (registers Actions, settings, and dependencies)
            └── icons
                └── agyIcon.svg                # Toolbar icon SVG resource
```

---

## 🛠️ Build, Run & Maintenance

### 1. Run Sandbox IDEA for Debugging (Development)
Run the following Gradle task in the project root directory to launch a sandbox IDEA instance with this plugin installed:
```bash
./gradlew runIde
```
*(In Windows PowerShell or CMD environment, use `.\gradlew.bat runIde`)*

### 2. Build Plugin Distribution (Build)
Run the following task to compile the project and generate the plugin `.zip` installation package under the `build/distributions/` directory:
```bash
./gradlew buildPlugin
```
After generating the package, you can manually install it in IDEA via `Settings` -> `Plugins` -> `⚙️ (Gear Icon)` -> `Install Plugin from Disk...` and select the `.zip` file.

### 3. Clean Build Cache & Artifacts (Clean)
When changing SDK configurations, encountering build cache conflicts, or needing a clean build, run the following task:
```bash
./gradlew clean
```
This command completely removes the `build` directory and temporary build cache files. Combine clean and build commands:
```bash
./gradlew clean buildPlugin -x buildSearchableOptions
```

---

## ⚙️ Instructions

1. **Open Settings**: Go to IDEA menu bar `File` -> `Settings` (on macOS, `IntelliJ IDEA` -> `Settings` / `Preferences`) -> `Tools` -> `AGY Terminal Launcher`.
2. **Configure Command**: Enter the command you want to automatically execute in the terminal into the `Launch Command` input field (default is `agy`), then click `Apply` / `OK`.
3. **Launch**: Click the **AGY Terminal Icon** in the IDEA toolbar or context menu. The plugin will automatically open the embedded terminal at the bottom and run the configured command for you.
