# AI_Check_Override｜第八週：模擬 AI「加同名 private explore」

`src/HeavyRover.java` 為教師模擬 AI 回覆，宣稱「加同名 private explore，execute 就會自動使用它」。與本人完成的 `Rover.java`、`HeavyRoverTry.java` 隔離編譯：

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out HeavyRoverTry
```

預測：可編譯，但產量不會變。實測：

```text
探索後: 6/5/2/1 （預期 6/6/2/1） 不符
完成後狀態維持: 6/5/2/1 （預期 6/6/2/1） 不符
```

診斷：父類別 `explore` 是 private，子類別看不到也無法覆寫；`execute` 仍呼叫 Rover 自己的 explore，產量維持 2。若在子類別的 explore 加 `@Override`，編譯器會報錯（method does not override or implement a method from a supertype），可藉此抓出錯誤。
最小修正：移除無效的 private explore，改為 `@Override protected int exploreYield() { return 3; }`（見 `../java-08/src/HeavyRover.java`），重跑全部相符。
