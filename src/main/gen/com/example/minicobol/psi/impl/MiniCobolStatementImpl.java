// This is a generated file. Not intended for manual editing.
package com.example.minicobol.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static com.example.minicobol.psi.MiniCobolTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.example.minicobol.psi.*;

public class MiniCobolStatementImpl extends ASTWrapperPsiElement implements MiniCobolStatement {

  public MiniCobolStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull MiniCobolVisitor visitor) {
    visitor.visitStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof MiniCobolVisitor) accept((MiniCobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public MiniCobolDataDivision getDataDivision() {
    return findChildByClass(MiniCobolDataDivision.class);
  }

  @Override
  @Nullable
  public MiniCobolDataEntry getDataEntry() {
    return findChildByClass(MiniCobolDataEntry.class);
  }

  @Override
  @Nullable
  public MiniCobolDisplayStatement getDisplayStatement() {
    return findChildByClass(MiniCobolDisplayStatement.class);
  }

  @Override
  @Nullable
  public MiniCobolIdentificationDivision getIdentificationDivision() {
    return findChildByClass(MiniCobolIdentificationDivision.class);
  }

  @Override
  @Nullable
  public MiniCobolParagraph getParagraph() {
    return findChildByClass(MiniCobolParagraph.class);
  }

  @Override
  @Nullable
  public MiniCobolPerformStatement getPerformStatement() {
    return findChildByClass(MiniCobolPerformStatement.class);
  }

  @Override
  @Nullable
  public MiniCobolProcedureDivision getProcedureDivision() {
    return findChildByClass(MiniCobolProcedureDivision.class);
  }

  @Override
  @Nullable
  public MiniCobolProgramIdStatement getProgramIdStatement() {
    return findChildByClass(MiniCobolProgramIdStatement.class);
  }

  @Override
  @Nullable
  public MiniCobolStopRunStatement getStopRunStatement() {
    return findChildByClass(MiniCobolStopRunStatement.class);
  }

  @Override
  @Nullable
  public MiniCobolWorkingStorageSection getWorkingStorageSection() {
    return findChildByClass(MiniCobolWorkingStorageSection.class);
  }

}
