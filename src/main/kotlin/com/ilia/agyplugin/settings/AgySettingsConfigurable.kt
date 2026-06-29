package com.ilia.agyplugin.settings

import com.intellij.openapi.options.Configurable
import com.intellij.ui.components.JBTextField
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent
import javax.swing.JPanel

class AgySettingsConfigurable : Configurable {

    private var myMainPanel: JPanel? = null
    private val myCommandText = JBTextField()

    override fun getDisplayName(): String {
        return "AGY 终端配置"
    }

    override fun createComponent(): JComponent {
        myMainPanel = FormBuilder.createFormBuilder()
            .addLabeledComponent("启动命令:", myCommandText, 1, false)
            .addComponentFillVertically(JPanel(), 0)
            .panel

        return myMainPanel!!
    }

    override fun isModified(): Boolean {
        val settings = AgySettingsState.instance
        return myCommandText.text != settings.command
    }

    override fun apply() {
        val settings = AgySettingsState.instance
        settings.command = myCommandText.text.trim()
    }

    override fun reset() {
        val settings = AgySettingsState.instance
        myCommandText.text = settings.command
    }

    override fun disposeUIResources() {
        myMainPanel = null
    }
}
