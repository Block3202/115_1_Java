# java-06｜第六週：Rover 與 Mission 物件合作

## 用途
目前狀態與行動規則搬進 `Rover`（教師提供），流程與日誌由 `Mission` 負責；`MissionLog` 只建立物件並印報表。

## 檔案
- `src/Mission.java`：本人完成 TODO 1（run：先檢查 isStopped、執行、記錄快照、指令 0 記錄後 returned=true 並 break）、TODO 2（countOk）、TODO 3（lowestEnergy，空清單回傳 -1）
- `src/Rover.java`、`MissionStep.java`、`MissionLog.java`、`RoverDemo.java`：教師提供

## 環境
實測環境：Java SE 17.0.18（`java -version`／`javac -version` 皆為 17）。講義目標為 JDK 21；本機 javac 17 不支援 `--release 21`，因此編譯指令未加該參數。

## 編譯與執行（在本專案目錄執行）
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
java -cp out RoverDemo
```

## 預期輸出（本人實測）
```text
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
---
成功/14/2/1
任務已停止/0
任務已停止/20
```

回歸測試：六條腳本與五筆固定狀態輸出，與第 4、5 週逐字相同。
