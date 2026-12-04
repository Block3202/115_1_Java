# AI_Check_Inheritance｜第七週：教師模擬 AI 的 HeavyRover

`src/HeavyRover.java` 是教師設計的**模擬 AI 錯誤回覆**（非真實對話），與本人完成的 `Rover.java`、`HeavyRoverTry.java` 放在此隔離目錄編譯，不與正式版混編。

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out HeavyRoverTry
```

實測（9 行「不符」）：

```text
鑽探後: 20/0/0/1 （預期 12/3/1/1） 不符
探索後: 14/2/1/1 （預期 6/5/2/1） 不符
任務完成後鑽探: 成功 （預期 任務已停止） 不符
完成後狀態維持: 14/2/1/2 （預期 6/5/2/1） 不符
能源剛好足夠時的狀態: 8/0/0/1 （預期 0/3/1/1） 不符
能源耗盡後無法充電: 成功 （預期 任務已停止） 不符
初始能源為零: 能源不足 （預期 任務已停止） 不符
初始已達標: 成功 （預期 任務已停止） 不符
達標後狀態維持: 20/5/0/1 （預期 20/5/0/0） 不符
```

診斷：子類別再宣告一份 private `energy`、`samples`，drill 改的是子類別那份，`getEnergy()` 讀的卻是父類別那份（欄位遮蔽）；也沒有檢查停止、沒有計行動次數。
最小修正：刪除重複欄位，drill 改為 `isStopped()` → `spendEnergy(DRILL_COST)` → `addSamples(DRILL_YIELD)` → `countAction()` → `drillCount++`（即 `../../115_11_20/java-07/src/HeavyRover.java`），重跑 15 行全部「相符」。
