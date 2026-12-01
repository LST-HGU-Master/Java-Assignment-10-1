import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.io.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

/**
 * 課題 10-1 (改訂版) Hero クラス単体テスト
 * 
 * @version (20261202)
 **/
public class HeroTest {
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
        Hero h = new Hero("ソウタ", 100);

        assertTrue(h instanceof Character, "HeroクラスはCharacterを継承していません!");

        Field[] fields = h.getClass().getDeclaredFields();
        for (Field fld : fields) {
            if ("name".equals(fld.getName()) && fld.getType() == String.class) {
                fail("Heroクラスで「String name;」を宣言してはいけません!（親クラスCharacterのフィールドを継承してください）");
            }
            if ("hp".equals(fld.getName()) && fld.getType() == int.class) {
                fail("Heroクラスで「int hp;」を宣言してはいけません!（親クラスCharacterのフィールドを継承してください）");
            }
        }
    }

    /**
     * コンストラクタ Hero(String, int) による初期化の検証
     */
    @Test
    public void testConstructor() {
        Hero h = new Hero("ソウタ", 148);

        assertEquals("ソウタ", h.name, "Heroクラスのコンストラクタでnameの初期化が不正です!");
        assertEquals(148, h.hp, "Heroクラスのコンストラクタでhpの初期化が不正です!");
    }

    /**
     * Hero.attack(Slime) によるダメージ処理（7ダメージ）および出力メッセージの検証
     */
    @Test
    public void testAttack() {
        Hero h = new Hero("レン", 120);
        Slime m = new Slime('C');
        int initialSlimeHp = m.hp;

        h.attack(m);

        // 1. ダメージ計算の検証（SlimeのHPが 7 減少しているか）
        assertEquals(initialSlimeHp - 7, m.hp, "Hero.attack() の hp 処理（7ダメージ）が不正です!");

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 2. 末尾改行のチェック
        assertTrue(rawOutput.endsWith("\n"),
            "Hero.attack() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );

        // 3. 行数チェック (全2行 + 末尾改行 = 要素数3)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(3, prints.length,
            "Hero.attack() の出力行数が不正です!（全2行の出力になっているか、不要な改行が入っていないか確認してください）"
        );

        // 4. 各行のメッセージ検証
        assertEquals("勇者レンの攻撃！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("スライムCに7ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
    }
}