// 類別：VipMember2（課堂延伸示範）
// 意義：老師先示範「不用 extends」的 VIP：把 Member 的 name、points、getName、getPoints、buy、addPoints
//       整段複製一份，看出重複程式碼（見 StandaloneVipMember）。
// 作用：改成 extends Member 之後，重複的欄位與方法全部刪除，只留下 VIP 自己才有的 bonusCount 與 claimBonus。
public class VipMember2 extends Member {
    // bonusCount：已領取加贈點數的次數；是 VIP 自己才有的欄位。
    private int bonusCount;

    // 建構子：第一行 super(name) 先執行父類別 Member 的建構子，再設定自己的欄位。
    public VipMember2(String name) {
        super(name);
        bonusCount = 0;
        System.out.println("VipMember2 建構子: " + name);
    }

    // getBonusCount：回傳已領取加贈的次數。
    public int getBonusCount() { return bonusCount; }

    // claimBonus：領取加贈 20 點，次數加 1；透過父類別 protected 的 addPoints 加點數。
    public void claimBonus() {
        addPoints(20);
        bonusCount++;
    }
}
