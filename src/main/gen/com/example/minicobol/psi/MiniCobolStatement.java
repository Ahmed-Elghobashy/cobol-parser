// This is a generated file. Not intended for manual editing.
package com.example.minicobol.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface MiniCobolStatement extends PsiElement {

  @Nullable
  MiniCobolDataDivision getDataDivision();

  @Nullable
  MiniCobolDataEntry getDataEntry();

  @Nullable
  MiniCobolDisplayStatement getDisplayStatement();

  @Nullable
  MiniCobolIdentificationDivision getIdentificationDivision();

  @Nullable
  MiniCobolParagraph getParagraph();

  @Nullable
  MiniCobolPerformStatement getPerformStatement();

  @Nullable
  MiniCobolProcedureDivision getProcedureDivision();

  @Nullable
  MiniCobolProgramIdStatement getProgramIdStatement();

  @Nullable
  MiniCobolStopRunStatement getStopRunStatement();

  @Nullable
  MiniCobolWorkingStorageSection getWorkingStorageSection();

}
