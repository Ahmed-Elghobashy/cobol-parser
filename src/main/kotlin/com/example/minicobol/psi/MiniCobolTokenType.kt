package com.example.minicobol.psi

import com.example.minicobol.MiniCobolLanguage
import com.intellij.psi.tree.IElementType

class MiniCobolTokenType(debugName: String) : IElementType(debugName, MiniCobolLanguage) {
    override fun toString(): String = "MiniCobolTokenType." + super.toString()
}
