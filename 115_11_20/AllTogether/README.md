# AllTogether｜第七週整合（課堂）

把完成的 Rover、HeavyRover、Mission、MissionStep、MissionLog 放在一起；MissionLog 除了原本一般車任務，另以 `HeavyRover` 執行同一份腳本 {1,1,2}。
第七週尚未覆寫探索產量，所以重型車結果與一般車相同（6/5/3、鑽探次數 0）——第八週才用 `exploreYield()` 讓重型車探索得 3 份。

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MissionLog
```
