package com.example.minicobol

import com.example.minicobol.parser.MiniCobolParser
import com.example.minicobol.psi.MiniCobolFile
import com.example.minicobol.psi.MiniCobolTypes
import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet

class MiniCobolParserDefinition : ParserDefinition {
    override fun createLexer(project: Project?): Lexer = MiniCobolLexerAdapter()

    override fun createParser(project: Project?): PsiParser = MiniCobolParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getWhitespaceTokens(): TokenSet = TokenSet.create(TokenType.WHITE_SPACE)

    override fun getCommentTokens(): TokenSet = TokenSet.EMPTY

    override fun getStringLiteralElements(): TokenSet = TokenSet.create(MiniCobolTypes.STRING)

    override fun createElement(node: ASTNode): PsiElement = MiniCobolTypes.Factory.createElement(node)

    override fun createFile(viewProvider: FileViewProvider): PsiFile = MiniCobolFile(viewProvider)

    override fun spaceExistenceTypeBetweenTokens(left: ASTNode, right: ASTNode): ParserDefinition.SpaceRequirements {
        return ParserDefinition.SpaceRequirements.MAY
    }

    companion object {
        private val FILE = IFileElementType(MiniCobolLanguage)
    }
}
