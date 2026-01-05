// This is a generated file. Not intended for manual editing.
package com.example.minicobol.parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static com.example.minicobol.psi.MiniCobolTypes.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class MiniCobolParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType root_, PsiBuilder builder_) {
    parseLight(root_, builder_);
    return builder_.getTreeBuilt();
  }

  public void parseLight(IElementType root_, PsiBuilder builder_) {
    boolean result_;
    builder_ = adapt_builder_(root_, builder_, this, null);
    Marker marker_ = enter_section_(builder_, 0, _COLLAPSE_, null);
    result_ = parse_root_(root_, builder_);
    exit_section_(builder_, 0, marker_, root_, result_, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType root_, PsiBuilder builder_) {
    return parse_root_(root_, builder_, 0);
  }

  static boolean parse_root_(IElementType root_, PsiBuilder builder_, int level_) {
    return file(builder_, level_ + 1);
  }

  /* ********************************************************** */
  // IDENTIFIER EQ NUMBER
  public static boolean condition(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "condition")) return false;
    if (!nextTokenIs(builder_, IDENTIFIER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFIER, EQ, NUMBER);
    exit_section_(builder_, marker_, CONDITION, result_);
    return result_;
  }

  /* ********************************************************** */
  // DATA_KW DIVISION_KW DOT
  public static boolean data_division(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_division")) return false;
    if (!nextTokenIs(builder_, DATA_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DATA_KW, DIVISION_KW, DOT);
    exit_section_(builder_, marker_, DATA_DIVISION, result_);
    return result_;
  }

  /* ********************************************************** */
  // level_number IDENTIFIER PIC_KW pic_clause value_clause? DOT
  public static boolean data_entry(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_entry")) return false;
    if (!nextTokenIs(builder_, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = level_number(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, IDENTIFIER, PIC_KW);
    result_ = result_ && pic_clause(builder_, level_ + 1);
    result_ = result_ && data_entry_4(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    exit_section_(builder_, marker_, DATA_ENTRY, result_);
    return result_;
  }

  // value_clause?
  private static boolean data_entry_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_entry_4")) return false;
    value_clause(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // STRING | IDENTIFIER | NUMBER
  public static boolean display_operand(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "display_operand")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DISPLAY_OPERAND, "<display operand>");
    result_ = consumeToken(builder_, STRING);
    if (!result_) result_ = consumeToken(builder_, IDENTIFIER);
    if (!result_) result_ = consumeToken(builder_, NUMBER);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // DISPLAY_KW display_operand+ DOT
  public static boolean display_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "display_statement")) return false;
    if (!nextTokenIs(builder_, DISPLAY_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DISPLAY_KW);
    result_ = result_ && display_statement_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    exit_section_(builder_, marker_, DISPLAY_STATEMENT, result_);
    return result_;
  }

  // display_operand+
  private static boolean display_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "display_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = display_operand(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!display_operand(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "display_statement_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // line_item*
  static boolean file(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "file")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!line_item(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "file", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // IDENTIFICATION_KW DIVISION_KW DOT
  public static boolean identification_division(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "identification_division")) return false;
    if (!nextTokenIs(builder_, IDENTIFICATION_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFICATION_KW, DIVISION_KW, DOT);
    exit_section_(builder_, marker_, IDENTIFICATION_DIVISION, result_);
    return result_;
  }

  /* ********************************************************** */
  // NUMBER
  public static boolean level_number(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "level_number")) return false;
    if (!nextTokenIs(builder_, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NUMBER);
    exit_section_(builder_, marker_, LEVEL_NUMBER, result_);
    return result_;
  }

  /* ********************************************************** */
  // line_number statement
  public static boolean line_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "line_item")) return false;
    if (!nextTokenIs(builder_, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = line_number(builder_, level_ + 1);
    result_ = result_ && statement(builder_, level_ + 1);
    exit_section_(builder_, marker_, LINE_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // NUMBER
  public static boolean line_number(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "line_number")) return false;
    if (!nextTokenIs(builder_, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NUMBER);
    exit_section_(builder_, marker_, LINE_NUMBER, result_);
    return result_;
  }

  /* ********************************************************** */
  // IDENTIFIER DOT
  public static boolean paragraph(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "paragraph")) return false;
    if (!nextTokenIs(builder_, IDENTIFIER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, IDENTIFIER, DOT);
    exit_section_(builder_, marker_, PARAGRAPH, result_);
    return result_;
  }

  /* ********************************************************** */
  // PERFORM_KW IDENTIFIER VARYING_KW IDENTIFIER FROM_KW NUMBER BY_KW NUMBER UNTIL_KW condition
  public static boolean perform_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "perform_statement")) return false;
    if (!nextTokenIs(builder_, PERFORM_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, PERFORM_KW, IDENTIFIER, VARYING_KW, IDENTIFIER, FROM_KW, NUMBER, BY_KW, NUMBER, UNTIL_KW);
    result_ = result_ && condition(builder_, level_ + 1);
    exit_section_(builder_, marker_, PERFORM_STATEMENT, result_);
    return result_;
  }

  /* ********************************************************** */
  // NUMBER LPAREN NUMBER RPAREN
  public static boolean pic_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pic_clause")) return false;
    if (!nextTokenIs(builder_, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, NUMBER, LPAREN, NUMBER, RPAREN);
    exit_section_(builder_, marker_, PIC_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // PROCEDURE_KW DIVISION_KW DOT
  public static boolean procedure_division(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "procedure_division")) return false;
    if (!nextTokenIs(builder_, PROCEDURE_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, PROCEDURE_KW, DIVISION_KW, DOT);
    exit_section_(builder_, marker_, PROCEDURE_DIVISION, result_);
    return result_;
  }

  /* ********************************************************** */
  // PROGRAM_ID_KW DOT IDENTIFIER DOT
  public static boolean program_id_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "program_id_statement")) return false;
    if (!nextTokenIs(builder_, PROGRAM_ID_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, PROGRAM_ID_KW, DOT, IDENTIFIER, DOT);
    exit_section_(builder_, marker_, PROGRAM_ID_STATEMENT, result_);
    return result_;
  }

  /* ********************************************************** */
  // identification_division
  //             | program_id_statement
  //             | data_division
  //             | working_storage_section
  //             | data_entry
  //             | procedure_division
  //             | paragraph
  //             | perform_statement
  //             | stop_run_statement
  //             | display_statement
  public static boolean statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STATEMENT, "<statement>");
    result_ = identification_division(builder_, level_ + 1);
    if (!result_) result_ = program_id_statement(builder_, level_ + 1);
    if (!result_) result_ = data_division(builder_, level_ + 1);
    if (!result_) result_ = working_storage_section(builder_, level_ + 1);
    if (!result_) result_ = data_entry(builder_, level_ + 1);
    if (!result_) result_ = procedure_division(builder_, level_ + 1);
    if (!result_) result_ = paragraph(builder_, level_ + 1);
    if (!result_) result_ = perform_statement(builder_, level_ + 1);
    if (!result_) result_ = stop_run_statement(builder_, level_ + 1);
    if (!result_) result_ = display_statement(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // STOP_KW RUN_KW DOT
  public static boolean stop_run_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "stop_run_statement")) return false;
    if (!nextTokenIs(builder_, STOP_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, STOP_KW, RUN_KW, DOT);
    exit_section_(builder_, marker_, STOP_RUN_STATEMENT, result_);
    return result_;
  }

  /* ********************************************************** */
  // VALUE_KW NUMBER
  public static boolean value_clause(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_clause")) return false;
    if (!nextTokenIs(builder_, VALUE_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, VALUE_KW, NUMBER);
    exit_section_(builder_, marker_, VALUE_CLAUSE, result_);
    return result_;
  }

  /* ********************************************************** */
  // WORKING_STORAGE_KW SECTION_KW DOT
  public static boolean working_storage_section(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "working_storage_section")) return false;
    if (!nextTokenIs(builder_, WORKING_STORAGE_KW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, WORKING_STORAGE_KW, SECTION_KW, DOT);
    exit_section_(builder_, marker_, WORKING_STORAGE_SECTION, result_);
    return result_;
  }

}
