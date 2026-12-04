# java-08｜第八週：覆寫與動態分派

## 用途
Rover 的探索產量改由可覆寫的 `exploreYield()` 決定；`HeavyRover` 以 `@Override` 覆寫產量為 3，並覆寫 `execute(int)` 讓指令 4 交給 `drill()`、其他指令交回 `super.execute`。`Mission` 只認得 `Rover`，執行時依實際物件選到子類別版本。

## 檔案
- `src/Rover.java`：TODO 1（`addSamples(exploreYield())`）
- `src/HeavyRover.java`：TODO 2（覆寫 exploreYield 回傳 3）、TODO 4（覆寫 execute，4→drill，其餘 super.execute）
- `src/CompareMissions.java`：TODO 3（兩台車都用 Rover 型態參考，各配一個新 Mission）
- `src/HeavyRoverTry.java`、`DrillMissionTry.java`：教師檢查程式（全部相符）
- `../AI_Check_Override/`：教師模擬 AI「同名 private explore」實驗
- `../AI_Check_Inheritance/`：第七週模擬 AI HeavyRover（重複欄位）實驗
- `../OverrideExample/`：課堂覆寫範例（Member／VipMember，describe 改用 super.describe()）

## 環境
實測環境：Java SE 17.0.18（`java -version`／`javac -version` 皆為 17）。講義目標為 JDK 21；本機 javac 17 不支援 `--release 21`，因此編譯指令未加該參數。

## 編譯與執行（在本專案目錄執行）
```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out CompareMissions
java -cp out HeavyRoverTry
java -cp out DrillMissionTry
```

## 預期輸出（本人實測）
```text
=== 一般探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
=== 重型探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
指令次數[0..3]=[0, 2, 0, 0]
步數=2, 成功=2, 拒絕=0, 略過=1
最低能源=8
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
電量百分比=40.0
```

HeavyRoverTry 15 行、DrillMissionTry 14 行全部「相符」（例：重型車：任務後狀態 6/6/2/1、一般車：指令4的結果 無效指令）。
