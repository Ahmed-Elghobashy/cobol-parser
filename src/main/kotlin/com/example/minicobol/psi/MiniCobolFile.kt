package com.example.minicobol.psi

import com.example.minicobol.MiniCobolFileType
import com.example.minicobol.MiniCobolLanguage
import com.intellij.extapi.psi.PsiFileBase
import com.intellij.psi.FileViewProvider

class MiniCobolFile(viewProvider: FileViewProvider) : PsiFileBase(viewProvider, MiniCobolLanguage) {
    override fun getFileType() = MiniCobolFileType

    override fun toString(): String = "MiniCobol File"
}
