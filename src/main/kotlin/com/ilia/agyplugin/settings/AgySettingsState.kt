package com.ilia.agyplugin.settings

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.components.service
import com.intellij.util.xmlb.XmlSerializerUtil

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
