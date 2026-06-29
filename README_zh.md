# AGY 终端启动器 (AGY Terminal Launcher) - IntelliJ IDEA 插件

[English](README.md) | 中文文档

这是一个专门为 IntelliJ IDEA 打造的效率插件。它在 IDEA 工具栏、导航栏及菜单中提供了快捷图标，点击即可一键唤起内置终端（Terminal）并自动运行指定的 AGY 命令行工具（默认执行 `agy`）。

---

## 🌟 功能特性

1. **一键唤起终端**：在 IDEA 顶部工具栏（Main Toolbar）、导航栏（NavBar Toolbar）、右侧主工具栏、右键上下文菜单以及 `Tools` 菜单中集成快捷入口，点击即可直接打开终端并自动输入并执行启动命令。
2. **可视化配置界面**：在 IDEA 设置界面中提供了专属配置项（`设置` -> `工具` -> `AGY 终端配置`）。
3. **支持自定义指令**：默认启动命令为 `agy`，用户可根据需求自定义修改为其他命令或携带附加参数（例如 `agy --verbose`）。

---

## 📁 项目结构

```text
.
├── build.gradle.kts                   # Gradle 自动化构建及 IntelliJ SDK 插件配置
├── settings.gradle.kts                # Gradle 项目名称与模块设置
├── gradle.properties                  # 项目参数、插件版本与 SDK 版本定义
└── src
    └── main
        ├── kotlin/com/ilia/agyplugin
        │   ├── AgyIcons.kt                    # 插件图标资源加载类
        │   ├── action
        │   │   └── AgyOpenTerminalAction.kt   # 点击图标触发的 Action 逻辑（唤起终端并发送命令）
        │   └── settings
        │       ├── AgySettingsConfigurable.kt # 设置界面 UI 组件与配置交互逻辑
        │       └── AgySettingsState.kt        # 插件配置状态持久化存储 (XML)
        └── resources
            ├── META-INF
            │   └── plugin.xml                 # 插件核心清单文件（注册 Action、设置项及系统依赖）
            └── icons
                └── agyIcon.svg                # 工具栏图标 SVG 资源
```

---

## 🛠️ 构建、运行与维护

### 1. 运行沙盒 IDEA 进行调试 (Development)
在项目根目录下运行以下 Gradle 任务，将启动一个包含了该插件的开发版沙盒 IDEA 实例：
```bash
./gradlew runIde
```
*(在 Windows PowerShell 或 CMD 环境中可使用 `.\gradlew.bat runIde`)*

### 2. 打包插件成品 (Build)
运行以下任务即可编译项目并在 `build/distributions/` 目录下生成打包好的 `.zip` 插件安装包：
```bash
./gradlew buildPlugin
```
生成安装包后，可在 IDEA 中通过 `设置 (Settings)` -> `插件 (Plugins)` -> `⚙️ (齿轮图标)` -> `Install Plugin from Disk...` 选择该 `.zip` 文件完成手动安装。

### 3. 清理构建缓存与产物 (Clean)
当更改了 SDK 配置、遇到了编译缓存冲突或需要重新构建干净的项目产物时，可以运行以下清理任务：
```bash
./gradlew clean
```
该指令会彻底清除 `build` 目录以及临时产生的编译缓存文件。组合运行清理与打包命令：
```bash
./gradlew clean buildPlugin -x buildSearchableOptions
```

---

## ⚙️ 使用说明

1. **打开设置**：进入 IDEA 菜单栏 `文件 (File)` -> `设置 (Settings)` (Mac 系统为 `Preferences`) -> `工具 (Tools)` -> `AGY 终端配置`。
2. **配置命令**：在 `启动命令` 输入框中输入你想要在终端自动执行的命令（默认为 `agy`），然后点击 `应用 (Apply)` / `确定 (OK)`。
3. **点击启动**：在 IDEA 工具栏或右键菜单中点击 **AGY 终端图标**，插件会自动唤起底部内嵌终端（Terminal）窗口并为你运行配置好的命令。
