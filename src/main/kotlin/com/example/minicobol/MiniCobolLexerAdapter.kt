package com.example.minicobol

import com.example.minicobol.lexer.MiniCobolLexer
import com.intellij.lexer.FlexAdapter

class MiniCobolLexerAdapter : FlexAdapter(MiniCobolLexer(null))
