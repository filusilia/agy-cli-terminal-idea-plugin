package com.ilia.agyplugin.settings

import com.intellij.openapi.options.Configurable
import com.intellij.ui.components.JBTextField
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent
import javax.swing.JPanel

/**
 * AGY 终端配置页面（设置 → 工具 → AGY 终端配置）。
 *
 * 提供一个文本框用于自定义启动命令，默认值为 "agy"。
 */
class AgySettingsConfigurable : Configurable {

    private var myMainPanel: JPanel? = null
    private val myCommandText = JBTextField()

    companion object {
        private const val DEFAULT_COMMAND = "agy"
    }

    override fun getDisplayName(): String = "AGY 终端配置"

    override fun createComponent(): JComponent {
        myCommandText.emptyText.text = DEFAULT_COMMAND

        myMainPanel = FormBuilder.createFormBuilder()
            .addLabeledComponent("启动命令:", myCommandText, 1, false)
            .addComponentFillVertically(JPanel(), 0)
            .panel

        // 加载当前持久化的值
        reset()

        return myMainPanel!!
    }

    override fun isModified(): Boolean {
        return myCommandText.text.trim() != AgySettingsState.instance.command
    }

    override fun apply() {
        val newCommand = myCommandText.text.trim()
        AgySettingsState.instance.command = newCommand.ifEmpty { DEFAULT_COMMAND }
        // 同步文本框显示值，避免空白命令残留
        myCommandText.text = AgySettingsState.instance.command
    }

    override fun reset() {
        myCommandText.text = AgySettingsState.instance.command
    }

    override fun disposeUIResources() {
        myMainPanel = null
    }
}
