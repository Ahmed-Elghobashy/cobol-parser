// This is a generated file. Not intended for manual editing.
package com.example.minicobol.psi;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import com.example.minicobol.psi.impl.*;

public interface MiniCobolTypes {

  IElementType CONDITION = new MiniCobolElementType("CONDITION");
  IElementType DATA_DIVISION = new MiniCobolElementType("DATA_DIVISION");
  IElementType DATA_ENTRY = new MiniCobolElementType("DATA_ENTRY");
  IElementType DISPLAY_OPERAND = new MiniCobolElementType("DISPLAY_OPERAND");
  IElementType DISPLAY_STATEMENT = new MiniCobolElementType("DISPLAY_STATEMENT");
  IElementType IDENTIFICATION_DIVISION = new MiniCobolElementType("IDENTIFICATION_DIVISION");
  IElementType LEVEL_NUMBER = new MiniCobolElementType("LEVEL_NUMBER");
  IElementType LINE_ITEM = new MiniCobolElementType("LINE_ITEM");
  IElementType LINE_NUMBER = new MiniCobolElementType("LINE_NUMBER");
  IElementType PARAGRAPH = new MiniCobolElementType("PARAGRAPH");
  IElementType PERFORM_STATEMENT = new MiniCobolElementType("PERFORM_STATEMENT");
  IElementType PIC_CLAUSE = new MiniCobolElementType("PIC_CLAUSE");
  IElementType PROCEDURE_DIVISION = new MiniCobolElementType("PROCEDURE_DIVISION");
  IElementType PROGRAM_ID_STATEMENT = new MiniCobolElementType("PROGRAM_ID_STATEMENT");
  IElementType STATEMENT = new MiniCobolElementType("STATEMENT");
  IElementType STOP_RUN_STATEMENT = new MiniCobolElementType("STOP_RUN_STATEMENT");
  IElementType VALUE_CLAUSE = new MiniCobolElementType("VALUE_CLAUSE");
  IElementType WORKING_STORAGE_SECTION = new MiniCobolElementType("WORKING_STORAGE_SECTION");

  IElementType BY_KW = new MiniCobolTokenType("BY");
  IElementType DATA_KW = new MiniCobolTokenType("DATA");
  IElementType DISPLAY_KW = new MiniCobolTokenType("DISPLAY");
  IElementType DIVISION_KW = new MiniCobolTokenType("DIVISION");
  IElementType DOT = new MiniCobolTokenType(".");
  IElementType EQ = new MiniCobolTokenType("=");
  IElementType FROM_KW = new MiniCobolTokenType("FROM");
  IElementType IDENTIFICATION_KW = new MiniCobolTokenType("IDENTIFICATION");
  IElementType IDENTIFIER = new MiniCobolTokenType("IDENTIFIER");
  IElementType LPAREN = new MiniCobolTokenType("(");
  IElementType NUMBER = new MiniCobolTokenType("NUMBER");
  IElementType PERFORM_KW = new MiniCobolTokenType("PERFORM");
  IElementType PIC_KW = new MiniCobolTokenType("PIC");
  IElementType PROCEDURE_KW = new MiniCobolTokenType("PROCEDURE");
  IElementType PROGRAM_ID_KW = new MiniCobolTokenType("PROGRAM-ID");
  IElementType RPAREN = new MiniCobolTokenType(")");
  IElementType RUN_KW = new MiniCobolTokenType("RUN");
  IElementType SECTION_KW = new MiniCobolTokenType("SECTION");
  IElementType STOP_KW = new MiniCobolTokenType("STOP");
  IElementType STRING = new MiniCobolTokenType("STRING");
  IElementType UNTIL_KW = new MiniCobolTokenType("UNTIL");
  IElementType VALUE_KW = new MiniCobolTokenType("VALUE");
  IElementType VARYING_KW = new MiniCobolTokenType("VARYING");
  IElementType WORKING_STORAGE_KW = new MiniCobolTokenType("WORKING-STORAGE");

  class Factory {
    public static PsiElement createElement(ASTNode node) {
      IElementType type = node.getElementType();
      if (type == CONDITION) {
        return new MiniCobolConditionImpl(node);
      }
      else if (type == DATA_DIVISION) {
        return new MiniCobolDataDivisionImpl(node);
      }
      else if (type == DATA_ENTRY) {
        return new MiniCobolDataEntryImpl(node);
      }
      else if (type == DISPLAY_OPERAND) {
        return new MiniCobolDisplayOperandImpl(node);
      }
      else if (type == DISPLAY_STATEMENT) {
        return new MiniCobolDisplayStatementImpl(node);
      }
      else if (type == IDENTIFICATION_DIVISION) {
        return new MiniCobolIdentificationDivisionImpl(node);
      }
      else if (type == LEVEL_NUMBER) {
        return new MiniCobolLevelNumberImpl(node);
      }
      else if (type == LINE_ITEM) {
        return new MiniCobolLineItemImpl(node);
      }
      else if (type == LINE_NUMBER) {
        return new MiniCobolLineNumberImpl(node);
      }
      else if (type == PARAGRAPH) {
        return new MiniCobolParagraphImpl(node);
      }
      else if (type == PERFORM_STATEMENT) {
        return new MiniCobolPerformStatementImpl(node);
      }
      else if (type == PIC_CLAUSE) {
        return new MiniCobolPicClauseImpl(node);
      }
      else if (type == PROCEDURE_DIVISION) {
        return new MiniCobolProcedureDivisionImpl(node);
      }
      else if (type == PROGRAM_ID_STATEMENT) {
        return new MiniCobolProgramIdStatementImpl(node);
      }
      else if (type == STATEMENT) {
        return new MiniCobolStatementImpl(node);
      }
      else if (type == STOP_RUN_STATEMENT) {
        return new MiniCobolStopRunStatementImpl(node);
      }
      else if (type == VALUE_CLAUSE) {
        return new MiniCobolValueClauseImpl(node);
      }
      else if (type == WORKING_STORAGE_SECTION) {
        return new MiniCobolWorkingStorageSectionImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
