# Inheritance_1｜第七週繼承範例（11/13 課堂）

依老師課堂步驟：複製 week07 examples（Member、MemberDemo、VipMember…），先只執行 Amy，再逐步打開 Bob 的程式觀察建構順序。
延伸示範 `VipMember2`：先寫成不 extends 的版本（把 Member 的欄位與方法整段複製，見 `StandaloneVipMember`），再改成 `extends Member` 並刪除重複部分。

```powershell
javac -encoding UTF-8 -d out src/*.java
java -cp out MemberDemo
```

實測輸出：

```text
Member 建構子: Amy
Member 建構子: Bob
VipMember 建構子: Bob
Amy 的點數=12
Bob 的點數=28
Bob 的獎勵次數=1
Member 建構子: Bob
VipMember2 建構子: Bob
Bob(VipMember2) 的點數=28
Bob(VipMember2) 的獎勵次數=1
```
