package com.ilia.agyplugin.action

import com.ilia.agyplugin.AgyIcons
import com.ilia.agyplugin.settings.AgySettingsState
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindowManager
import org.jetbrains.plugins.terminal.TerminalToolWindowManager
import java.io.OutputStream

class AgyOpenTerminalAction : AnAction() {

    init {
        templatePresentation.icon = AgyIcons.AGY_ICON
    }

    override fun actionPerformed(e: AnActionEvent) {

        val project = e.project ?: return
        val command = AgySettingsState.instance.command.ifBlank { "agy" }

        openTerminalAndRunCommand(project, command)
    }

    private fun openTerminalAndRunCommand(project: Project, command: String) {
        val workingDirectory = project.basePath

        try {
            val toolWindowManager = ToolWindowManager.getInstance(project)
            val toolWindow = toolWindowManager.getToolWindow("Terminal")

            // 确保 Terminal 工具窗口激活显示
            toolWindow?.activate(Runnable {
                executeTerminalCommand(project, workingDirectory, command)
            }) ?: run {
                executeTerminalCommand(project, workingDirectory, command)
            }
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    private fun executeTerminalCommand(project: Project, workingDirectory: String?, command: String) {
        try {
            val terminalManager = TerminalToolWindowManager.getInstance(project)
            // 尝试多种 API 方法以适配 IntelliJ IDEA 各种新旧版本
            var widget: Any? = invokeMethod(terminalManager, "createLocalShellWidget", workingDirectory, "AGY Terminal")
                ?: invokeMethod(terminalManager, "createLocalShellWidget", workingDirectory)


            if (widget == null) {
                widget = invokeMethod(terminalManager, "createShellWidget", workingDirectory, "AGY Terminal", true, true)
                    ?: invokeMethod(terminalManager, "createShellWidget", workingDirectory, "AGY Terminal")
                    ?: invokeMethod(terminalManager, "createShellWidget", workingDirectory)
            }

            if (widget == null) {
                widget = invokeMethod(terminalManager, "openTerminalIn", workingDirectory)
            }

            if (widget == null) {
                widget = invokeMethod(terminalManager, "newTab", workingDirectory)
            }

            if (widget != null) {
                executeCommandOnWidget(widget, command)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun invokeMethod(target: Any, methodName: String, vararg args: Any?): Any? {
        val methods = target.javaClass.methods.filter { it.name == methodName }
        for (method in methods) {
            if (method.parameterCount == args.size) {
                try {
                    return method.invoke(target, *args)
                } catch (e: Exception) {
                    // 忽略异常，尝试下一个重载方法
                }
            }
        }
        return null
    }

    private fun executeCommandOnWidget(widget: Any, command: String) {
        try {
            // 方式 A: executeCommand
            val executed = invokeMethod(widget, "executeCommand", command)
            if (executed != null) return

            // 方式 B: sendCommandToExecute
            val sendExecuted = invokeMethod(widget, "sendCommandToExecute", command)
            if (sendExecuted != null) return

            // 方式 C: 通过 TtyConnector 写入字符流
            val ttyConnector = invokeMethod(widget, "getTtyConnector")
            if (ttyConnector != null) {
                val writeResult = invokeMethod(ttyConnector, "write", "$command\n")
                    ?: invokeMethod(ttyConnector, "write", "$command\r\n")
                if (writeResult != null) return

                val outputStream = invokeMethod(ttyConnector, "getOutputStream") as? OutputStream
                if (outputStream != null) {
                    outputStream.write("$command\n".toByteArray(Charsets.UTF_8))
                    outputStream.flush()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
