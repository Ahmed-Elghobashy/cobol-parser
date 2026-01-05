package com.example.minicobol

import com.example.minicobol.psi.MiniCobolTypes
import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors
import com.intellij.openapi.editor.HighlighterColors
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighter
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IElementType

class MiniCobolSyntaxHighlighter : SyntaxHighlighter {
    override fun getHighlightingLexer(): Lexer = MiniCobolLexerAdapter()

    override fun getTokenHighlights(tokenType: IElementType): Array<TextAttributesKey> {
        return when (tokenType) {
            MiniCobolTypes.IDENTIFIER -> IDENTIFIER_KEYS
            MiniCobolTypes.NUMBER -> NUMBER_KEYS
            MiniCobolTypes.STRING -> STRING_KEYS
            MiniCobolTypes.DOT, MiniCobolTypes.EQ, MiniCobolTypes.LPAREN, MiniCobolTypes.RPAREN -> OPERATOR_KEYS
            TokenType.BAD_CHARACTER -> BAD_CHAR_KEYS
            MiniCobolTypes.IDENTIFICATION_KW,
            MiniCobolTypes.DIVISION_KW,
            MiniCobolTypes.PROGRAM_ID_KW,
            MiniCobolTypes.DATA_KW,
            MiniCobolTypes.WORKING_STORAGE_KW,
            MiniCobolTypes.SECTION_KW,
            MiniCobolTypes.PROCEDURE_KW,
            MiniCobolTypes.PERFORM_KW,
            MiniCobolTypes.VARYING_KW,
            MiniCobolTypes.FROM_KW,
            MiniCobolTypes.BY_KW,
            MiniCobolTypes.UNTIL_KW,
            MiniCobolTypes.STOP_KW,
            MiniCobolTypes.RUN_KW,
            MiniCobolTypes.DISPLAY_KW,
            MiniCobolTypes.PIC_KW,
            MiniCobolTypes.VALUE_KW -> KEYWORD_KEYS
            else -> EMPTY_KEYS
        }
    }

    companion object {
        private val KEYWORD = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_KEYWORD",
            DefaultLanguageHighlighterColors.KEYWORD
        )
        private val IDENTIFIER = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_IDENTIFIER",
            DefaultLanguageHighlighterColors.IDENTIFIER
        )
        private val NUMBER = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_NUMBER",
            DefaultLanguageHighlighterColors.NUMBER
        )
        private val STRING = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_STRING",
            DefaultLanguageHighlighterColors.STRING
        )
        private val OPERATOR = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_OPERATOR",
            DefaultLanguageHighlighterColors.OPERATION_SIGN
        )
        private val BAD_CHAR = TextAttributesKey.createTextAttributesKey(
            "MINICOBOL_BAD_CHARACTER",
            HighlighterColors.BAD_CHARACTER
        )

        private val KEYWORD_KEYS = arrayOf(KEYWORD)
        private val IDENTIFIER_KEYS = arrayOf(IDENTIFIER)
        private val NUMBER_KEYS = arrayOf(NUMBER)
        private val STRING_KEYS = arrayOf(STRING)
        private val OPERATOR_KEYS = arrayOf(OPERATOR)
        private val BAD_CHAR_KEYS = arrayOf(BAD_CHAR)
        private val EMPTY_KEYS = emptyArray<TextAttributesKey>()
    }
}
