# MiniCobol IntelliJ Plugin

Minimal IntelliJ IDEA plugin that parses a subset of Cobol based on the provided grammar.

## Supported subset
- Identification, data, and procedure divisions
- Program ID statements
- Working-storage section
- Simple data entries with PIC 9(n) and optional VALUE
- Paragraph labels
- PERFORM ... VARYING ... UNTIL ...
- STOP RUN
- DISPLAY with string/identifier/number
- Line numbers parsed as numeric tokens at the start of each line

## Sample
```
01 IDENTIFICATION DIVISION.
02 PROGRAM-ID. HELLO.
03 DATA DIVISION.
04 WORKING-STORAGE SECTION.
05 01 WS-A PIC 9(2) VALUE 0.
06 PROCEDURE DIVISION.
07 A-PARA.
08 PERFORM B-PARA VARYING WS-A FROM 2 BY 2 UNTIL WS-A=12
09 STOP RUN.
10 B-PARA.
11 DISPLAY 'B-PARA ' WS-A.
12 DISPLAY 'B-PARA'.
```

## Build (Gradle 8.x)
```
/opt/homebrew/opt/gradle@8/bin/gradle buildPlugin
```

## Run in IDE (Gradle 8.x)
```
/opt/homebrew/opt/gradle@8/bin/gradle runIde
```
