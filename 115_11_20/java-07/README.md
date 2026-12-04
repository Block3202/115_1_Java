# java-07｜第七週：繼承 HeavyRover

## 用途
`HeavyRover extends Rover`（is-a），新增鑽探 `drill()`：-8 能源、+3 樣本、行動與鑽探次數各 +1。Rover 新增 protected `spendEnergy` 並重構 explore／scan，子類別透過 protected 方法改狀態，不重複宣告父類別欄位。

## 檔案
- `src/Rover.java`：TODO 1（spendEnergy；explore、scan 改用 spendEnergy／addSamples／countAction）
- `src/HeavyRover.java`：TODO 2（private int drillCount，建構子設 0，getter）、TODO 3（drill：先檢查停止，再 spendEnergy，成功才更新）
- `src/HeavyRoverTry.java`：教師檢查程式
- `../../115_11_27/AI_Check_Inheritance/`：教師模擬 AI 錯誤 HeavyRover 的隔離實驗（老師於 11/27 課堂示範）
- `../AllTogether/`：課堂整合專案（MissionLog 另以 HeavyRover 跑同一腳本）

## 環境
實測環境：Java SE 17.0.18（`java -version`／`javac -version` 皆為 17）。講義目標為 JDK 21；本機 javac 17 不支援 `--release 21`，因此編譯指令未加該參數。

## 編譯與執行（在本專案目錄執行）
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
java -cp out HeavyRoverTry
```

## 預期輸出（本人實測）
```text
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/5/2/1 （預期 6/5/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/5/2/1 （預期 6/5/2/1） 相符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
```

MissionLog 預設輸出與第 6 週相同（重構不改行為）。
