# java-01｜第一週：HelloCourse 與 GreetingApp

## 用途
把 C# WinForms 的 `BuildGreeting` 移植為不依賴 UI 的 Java 方法 `buildGreeting`：回傳 `"Hello, " + 姓名 + "!"`，方法內不輸出，由 `main` 決定呈現。

## 檔案
- `src/HelloCourse.java`：課堂範例（依講義 D3 第一行改為 `Hello, my Java course!`）
- `src/GreetingApp.java`：完成 TODO 的 `buildGreeting`

## 環境
實測環境：Java SE 17.0.18（`java -version`／`javac -version` 皆為 17）。講義目標為 JDK 21；本機 javac 17 不支援 `--release 21`，因此編譯指令未加該參數。

## 編譯與執行（在本專案目錄執行）
```powershell
javac -encoding UTF-8 -d out src/HelloCourse.java src/GreetingApp.java
java -cp out HelloCourse
java -cp out GreetingApp
```

## 預期輸出（本人實測）
```text
Hello, my Java course!
Course: Object-Oriented Programming
---
Hello, Ada!
Hello, Grace!
Hello, Ada Lovelace!
```
