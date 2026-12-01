# 課題 10-1: 抽象クラス

### 課題の説明
抽象クラス`Character`を継承し、次の仕様を満たす`Hero`クラス（勇者）と`Cleric`クラス（聖職者）を作成しなさい。<br>
作成後には`ProgA1.main()`を起動し、その実行結果が実行例と同じになることを確認すること。

- 勇者クラス(`Hero`)
  - コンストラクタで「名前」「HP」の順に引数を受け取り、初期化する。
  - `attack(Slime s)`メソッドでは、対象スライムに7ポイントのダメージを与え、以下のように表示する（`X`はスライムの`suffix`）。
  ```
  勇者[名前]の攻撃！
  スライム[X]に7ポイントのダメージをあたえた！
  ```
- 聖職者クラス（`Cleric`）
  - `int`型のフィールド`mp`をもつ。
  - コンストラクタで「名前」「HP」「MP」の順に引数を受け取り、初期化する。
  - `attack(Slime s)`メソッドでは、自身の`mp`に応じて次のように処理する。<br>
    ・`mp`が3以上の場合：`mp`を3消費し、対象スライムに4ポイントのダメージを与え、以下のように表示する。<br>
  ```
  聖職者[名前]の攻撃！
  スライム[X]に4ポイントのダメージをあたえた！
  ```
  　　・`mp`が3未満の場合：`mp`の消費やダメージは行わず、以下のように表示する。
  ```
  聖職者[名前]はMPが足りない！
  ```

### Characterクラス (変更・提出不要)
```java
public abstract class Character
{
    String name;
    int hp;

    public void run() // 逃げる
    {
       System.out.println(this.name + "は逃げ出した。");
       System.out.println("最終HPは" + this.hp + "でした。");
    }
    
    public abstract void attack(Slime s);
}
```

### Slimeクラスの変更・提出は不要です

### ProgA1.java (変更・提出不要)
```java
public class ProgA1 {

    public static void main(String arg[])
    {
        Hero hr = new Hero("ソウタ", 100);
        Cleric clr = new Cleric("ミナ",30, 4);
        Slime slm = new Slime('B');
        hr.attack(slm);
        clr.attack(slm);// MP: 4 -> 1 に減少、ダメージ4
        clr.attack(slm);// MP: 1 のため失敗
        slm.run();
        clr.run();
    }
    
}
```

### 実行例（Slime の初期 HP が 18 の場合：18 - 7 - 4 = 7）
```
勇者ソウタの攻撃！
スライムBに7ポイントのダメージをあたえた！
聖職者ミナの攻撃！
スライムBに4ポイントのダメージをあたえた！
聖職者ミナはMPが足りない！
スライムBは逃げ出した！(HP:7)
ミナは逃げ出した。
最終HPは30でした。
```
