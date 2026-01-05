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

public class MiniCobolDataEntryImpl extends ASTWrapperPsiElement implements MiniCobolDataEntry {

  public MiniCobolDataEntryImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull MiniCobolVisitor visitor) {
    visitor.visitDataEntry(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof MiniCobolVisitor) accept((MiniCobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public MiniCobolLevelNumber getLevelNumber() {
    return findNotNullChildByClass(MiniCobolLevelNumber.class);
  }

  @Override
  @NotNull
  public MiniCobolPicClause getPicClause() {
    return findNotNullChildByClass(MiniCobolPicClause.class);
  }

  @Override
  @Nullable
  public MiniCobolValueClause getValueClause() {
    return findChildByClass(MiniCobolValueClause.class);
  }

}
