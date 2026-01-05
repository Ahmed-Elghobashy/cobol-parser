package com.example.minicobol.lexer;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import com.example.minicobol.psi.MiniCobolTypes;

%%

%public
%class MiniCobolLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
WHITE_SPACE = [ \t\f]+
LINE_BREAK = (\r\n|\r|\n)
NUMBER = [0-9]+
IDENTIFIER = [A-Z][A-Z0-9-]*
STRING = \'([^\'\r\n]|\'\')*\'

%%

<YYINITIAL> {LINE_BREAK} { return TokenType.WHITE_SPACE; }
<YYINITIAL> {WHITE_SPACE} { return TokenType.WHITE_SPACE; }

<YYINITIAL> "IDENTIFICATION" { return MiniCobolTypes.IDENTIFICATION_KW; }
<YYINITIAL> "DIVISION" { return MiniCobolTypes.DIVISION_KW; }
<YYINITIAL> "PROGRAM-ID" { return MiniCobolTypes.PROGRAM_ID_KW; }
<YYINITIAL> "DATA" { return MiniCobolTypes.DATA_KW; }
<YYINITIAL> "WORKING-STORAGE" { return MiniCobolTypes.WORKING_STORAGE_KW; }
<YYINITIAL> "SECTION" { return MiniCobolTypes.SECTION_KW; }
<YYINITIAL> "PROCEDURE" { return MiniCobolTypes.PROCEDURE_KW; }
<YYINITIAL> "PERFORM" { return MiniCobolTypes.PERFORM_KW; }
<YYINITIAL> "VARYING" { return MiniCobolTypes.VARYING_KW; }
<YYINITIAL> "FROM" { return MiniCobolTypes.FROM_KW; }
<YYINITIAL> "BY" { return MiniCobolTypes.BY_KW; }
<YYINITIAL> "UNTIL" { return MiniCobolTypes.UNTIL_KW; }
<YYINITIAL> "STOP" { return MiniCobolTypes.STOP_KW; }
<YYINITIAL> "RUN" { return MiniCobolTypes.RUN_KW; }
<YYINITIAL> "DISPLAY" { return MiniCobolTypes.DISPLAY_KW; }
<YYINITIAL> "PIC" { return MiniCobolTypes.PIC_KW; }
<YYINITIAL> "VALUE" { return MiniCobolTypes.VALUE_KW; }

<YYINITIAL> {STRING} { return MiniCobolTypes.STRING; }
<YYINITIAL> {NUMBER} { return MiniCobolTypes.NUMBER; }
<YYINITIAL> {IDENTIFIER} { return MiniCobolTypes.IDENTIFIER; }

<YYINITIAL> "." { return MiniCobolTypes.DOT; }
<YYINITIAL> "(" { return MiniCobolTypes.LPAREN; }
<YYINITIAL> ")" { return MiniCobolTypes.RPAREN; }
<YYINITIAL> "=" { return MiniCobolTypes.EQ; }

. { return TokenType.BAD_CHARACTER; }
