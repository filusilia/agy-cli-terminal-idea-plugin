package com.ilia.agyplugin.settings

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.service
import com.intellij.util.xmlb.XmlSerializerUtil

/**
 * AGY 插件的持久化设置状态。
 *
 * 存储位置：`AgyPluginSettings.xml`（在 IDE 配置目录中）。
 *
 * 当前支持的配置项：
 * - [command]: 在终端中自动执行的命令，默认值为 `"agy"`。
 */
@State(
    name = "com.ilia.agyplugin.settings.AgySettingsState",
    storages = [Storage("AgyPluginSettings.xml")]
)
class AgySettingsState : PersistentStateComponent<AgySettingsState> {

    var command: String = "agy"

    override fun getState(): AgySettingsState = this

    override fun loadState(state: AgySettingsState) {
        XmlSerializerUtil.copyBean(state, this)
    }

    companion object {
        val instance: AgySettingsState
            get() = service()
    }
}
