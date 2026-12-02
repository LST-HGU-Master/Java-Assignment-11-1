# 課題 11-1: カプセル化

### 課題の説明
「アクセス修飾の定石」に従って以下の`Hero`クラスの２つのフィールドをカプセル化し、`Hero`クラスに適切なgetter / setterメソッドを追加しなさい。

また、カプセル化後も実行結果が実行例と同じになるように`ProgB1.main`メソッドを修正しなさい。
> **【重要】コンパイルに関する注意**
> ：この課題では、`Hero` クラスのフィールドを `private` に変更したあと、`ProgB1.main()` 内の直接アクセス（`h.name` や `h.hp`）もメソッド呼び出しへ正しく書き換えないと、プロジェクト全体がコンパイルエラーとなり**全ての自動テストが失敗**します。必ず2つのファイルをセットで修正してください。

### 【カプセル化の仕様（`Hero` クラス）】

---

1. **フィールドのアクセス修飾**：
   * `name` フィールドと `hp` フィールドを **`private`** に変更する（初期値は変更しないこと）。
2. **追加するメソッド（すべて `public`）**：

| メソッド名 | 引数のリスト | 戻り値 | 処理内容 |
| :--- | :--- | :--- | :--- |
| `getName` | なし | `String` | フィールド `name` の値を返す |
| `setName` | `String name` | `void` | 引数で受け取った値をフィールド `name` に代入する |
| `getHp` | なし | `int` | フィールド `hp` の値を返す |
| `setHp` | `int hp` | `void` | 引数で受け取った値をフィールド `hp` に代入する |

---

### 提出・編集対象ファイル

| ファイル名 | 扱い | 内容 |
| :--- | :--- | :--- |
| `Hero.java` | **編集・提出対象** | フィールドを `private` にし、`getName` / `setName` / `getHp` / `setHp` を追加する。 |
| `ProgB1.java` | **編集・提出対象** | フィールドへの直接代入・参照を setter / getter の呼び出しに変更する。 |

---

### Hero クラス（カプセル化する）
```java
public class Hero
{
    String name = "??";
    int hp = 0;

    public void run()
    {
        System.out.println(this.name + "は逃げ出した！");
    }
}
```

### ProgB1クラス（`Hero`クラスのカプセル化後も同様の結果が得られるように変更する）
```java
public class ProgB1 {

    public static void main(String[] args) {
        Hero h = new Hero();
        h.name = "ソウタ";
        h.hp = 120;

        System.out.println("勇者" + h.name + " (HP:" + h.hp + ") が誕生した！");
    }

}
```

### 実行例
```
勇者ソウタ (HP:120) が誕生した！
```
