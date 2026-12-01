import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.io.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

/**
 * 課題 10-1 (改訂版) Cleric クラス単体テスト
 * 
 * @version (20261202)
 **/
public class ClericTest {
    private PrintStream originalOut;
    private ByteArrayOutputStream bos;

    @BeforeEach
    void before() {
        originalOut = System.out;
        bos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bos));
    }

    @AfterEach
    void after() {
        System.setOut(originalOut);
    }

    /**
     * Character クラスの継承およびフィールド重複定義（隠蔽）がないかの検証
     */
    @Test
    public void testExtendCharacter() {
        Cleric c = new Cleric("ミナ", 30, 10);

        assertTrue(c instanceof Character, "ClericクラスはCharacterを継承していません!");

        Field[] fields = c.getClass().getDeclaredFields();
        for (Field fld : fields) {
            if ("name".equals(fld.getName()) && fld.getType() == String.class) {
                fail("Clericクラスで「String name;」を宣言してはいけません!（親クラスCharacterのフィールドを継承してください）");
            }
            if ("hp".equals(fld.getName()) && fld.getType() == int.class) {
                fail("Clericクラスで「int hp;」を宣言してはいけません!（親クラスCharacterのフィールドを継承してください）");
            }
        }
    }

    /**
     * コンストラクタ Cleric(String, int, int) による初期化の検証
     */
    @Test
    public void testConstructor() {
        Cleric c = new Cleric("ミナ", 35, 12);

        assertEquals("ミナ", c.name, "Clericクラスのコンストラクタでnameの初期化が不正です!");
        assertEquals(35, c.hp, "Clericクラスのコンストラクタでhpの初期化が不正です!");
        assertEquals(12, c.mp, "Clericクラスのコンストラクタでmpの初期化が不正です!");
    }

    /**
     * Cleric.attack(Slime) の通常攻撃時（mp >= 3）のMP消費・ダメージ・出力検証
     */
    @Test
    public void testAttackEnoughMp() {
        // 境界値テストとして mp = 3 で実行
        Cleric c = new Cleric("ミナ", 30, 3);
        Slime m = new Slime('B');
        int initialSlimeHp = m.hp;

        c.attack(m);

        // 1. MP消費とダメージ計算の検証
        assertEquals(0, c.mp, "Cleric.attack() で MP が 3 消費されていません!");
        assertEquals(initialSlimeHp - 4, m.hp, "Cleric.attack() の hp 処理（4ダメージ）が不正です!");

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 2. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "Cleric.attack() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );

        // 3. 行数チェック (全2行 + 末尾改行 = 要素数3)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(3, prints.length,
            "Cleric.attack() の通常攻撃時の出力行数が不正です!（全2行の出力になっているか確認してください）"
        );

        // 4. 各行のメッセージ検証
        assertEquals("聖職者ミナの攻撃！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("スライムBに4ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
    }

    /**
     * Cleric.attack(Slime) のMP不足時（mp < 3）の挙動・出力検証
     */
    @Test
    public void testAttackNotEnoughMp() {
        // 境界値テストとして mp = 2 で実行
        Cleric c = new Cleric("ミナ", 30, 2);
        Slime m = new Slime('B');
        int initialSlimeHp = m.hp;

        c.attack(m);

        // 1. MPも敵HPも変化していないことを検証
        assertEquals(2, c.mp, "MP不足時に MP が消費されてしまっています!");
        assertEquals(initialSlimeHp, m.hp, "MP不足時に敵へダメージを与えてしまっています!");

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 2. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "Cleric.attack()（MP不足時）の出力末尾に改行がありません! println を使用しているか確認してください。"
        );

        // 3. 行数チェック (全1行 + 末尾改行 = 要素数2)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(2, prints.length,
            "Cleric.attack()（MP不足時）の出力行数が不正です!（全1行の出力になっているか確認してください）"
        );

        // 4. メッセージ検証
        assertEquals("聖職者ミナはMPが足りない！", prints[0], "MP不足時の出力メッセージが正しくありません!");
    }
}