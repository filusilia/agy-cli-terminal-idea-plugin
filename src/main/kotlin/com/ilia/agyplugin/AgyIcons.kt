package com.ilia.agyplugin

import com.intellij.openapi.util.IconLoader
import javax.swing.Icon

/**
 * AGY 插件图标资源集中管理。
 *
 * 注意：图标路径必须以 "/" 开头（classpath 根），
 * 且文件名需要与 resources/icons/ 目录下的实际文件一致。
 */
object AgyIcons {
    @JvmField
    val AGY_ICON: Icon = IconLoader.getIcon("/icons/agy_logo.svg", AgyIcons::class.java)
}
