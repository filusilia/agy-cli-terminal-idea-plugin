package com.ilia.agyplugin.action

import com.intellij.terminal.ui.TerminalWidget
import com.ilia.agyplugin.AgyIcons
import com.ilia.agyplugin.settings.AgySettingsState
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.diagnostic.logger
import com.intellij.openapi.project.DumbAwareAction
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindowManager
import org.jetbrains.plugins.terminal.TerminalToolWindowManager

/**
 * 工具栏按钮 Action：点击后在 IDEA 内置 Terminal 中打开一个新 Tab 并自动执行 AGY 命令。
 *
 * 继承 [DumbAwareAction]，使索引（indexing）期间也可用。
 */
class AgyOpenTerminalAction : DumbAwareAction() {

    companion object {
        private val LOG = logger<AgyOpenTerminalAction>()
        private const val TERMINAL_TAB_NAME = "AGY Terminal"
        private const val NOTIFICATION_GROUP_ID = "AGY Terminal"
    }

    init {
        templatePresentation.icon = AgyIcons.AGY_ICON
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val command = AgySettingsState.instance.command.ifBlank { "agy" }
        openTerminalAndRunCommand(project, command)
    }

    // ────────────────────────── Terminal 打开流程 ──────────────────────────

    private fun openTerminalAndRunCommand(project: Project, command: String) {
        val workingDirectory = project.basePath

        try {
            val toolWindow = ToolWindowManager.getInstance(project).getToolWindow("Terminal")

            if (toolWindow == null) {
                notifyError(project, "未找到 Terminal 工具窗口，请确保已启用内置 Terminal 插件")
                return
            }

            // 激活 Terminal 工具窗口后再创建 Shell 标签页
            toolWindow.activate {
                createShellAndExecute(project, workingDirectory, command)
            }
        } catch (ex: Exception) {
            LOG.error("打开终端失败: $command", ex)
            notifyError(project, "打开终端失败: ${ex.localizedMessage}")
        }
    }

    // ────────────────────────── Shell Widget 创建 ──────────────────────────

    @Suppress("DEPRECATION")
    private fun createShellAndExecute(project: Project, workingDirectory: String?, command: String) {
        try {
            val terminalManager = TerminalToolWindowManager.getInstance(project)
            val widget: TerminalWidget = terminalManager.createShellWidget(workingDirectory, TERMINAL_TAB_NAME, true, true)
            widget.sendCommandToExecute(command)
        } catch (e: Exception) {
            LOG.error("执行终端命令失败: $command", e)
            notifyError(project, "执行终端命令失败: ${e.localizedMessage}")
        }
    }

    // ────────────────────────── 通知工具方法 ──────────────────────────

    private fun notifyError(project: Project, content: String) {
        NotificationGroupManager.getInstance()
            .getNotificationGroup(NOTIFICATION_GROUP_ID)
            .createNotification("AGY Terminal", content, NotificationType.ERROR)
            .notify(project)
    }
}
