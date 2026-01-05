package com.example.minicobol

import com.intellij.openapi.fileTypes.LanguageFileType

object MiniCobolFileType : LanguageFileType(MiniCobolLanguage) {
    override fun getName(): String = "MiniCobol"
    override fun getDescription(): String = "Minimal Cobol file"
    override fun getDefaultExtension(): String = "cob"
    override fun getIcon() = MiniCobolIcons.FILE
}
