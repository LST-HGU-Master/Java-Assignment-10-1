import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.io.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
/**
 * @version (20220624)
 * @version (20261201) revised for lifecycle management, safe string comparison, and strict output validation
 */
public class HeroTest {
    private PrintStream originalOut;
    private ByteArrayOutputStream bos;

    @BeforeEach
    void before() {
        // 標準出力（System.out）のバックアップとリダイレクト
        originalOut = System.out;
        bos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bos));
    }

    @AfterEach
    void after() {
        // 標準出力の復元
        System.setOut(originalOut);
    }

    @Test
    public void testExtendCharacter()
    {
        // action
        Hero h = new Hero("太郎", 100);

        // assertion
        assertTrue(h instanceof Character,"HeroクラスはCharacterを継承していません!");
        
        Field[] fields = h.getClass().getDeclaredFields();
        for (Field fld : fields) {
            if ("name".equals(fld.getName()) && fld.getType() == String.class) {
                fail("Heroクラスで「String name;」を宣言してはいけません!（理由がわからない場合は教員に相談しましょう）");
            }
            if ("hp".equals(fld.getName()) && fld.getType() == int.class) {
                fail("Heroクラスで「int hp;」を宣言してはいけません!（理由がわからない場合は教員に相談しましょう）");
            }
        }
    }

    @Test
    public void testConstructor()
    {
        // action
        Hero h = new Hero("太郎", 148);

        // assertion
        assertEquals("太郎", h.name,"Heroクラスのコンストラクタでnameの初期化が不正です!");
        assertEquals(148, h.hp,"Heroクラスのコンストラクタでhpの初期化が不正です!");
    }

    @Test
    public void testAttack()
    {
        // action
        Hero h = new Hero("二郎", 148);
        Slime m = new Slime('A');
        h.attack(m);

        // 1. ダメージ計算の検証（Slimeの初期HP 18 から 5 減算されて 13 になるか）
        assertEquals(13, m.hp, "Hero.attack() の hp 処理（5ダメージ）が不正です!");

        String rawOutput = bos.toString().replace("\r\n", "\n");

        // 2. 末尾改行のチェック (print ではなく println の使用を強制)
        assertTrue(rawOutput.endsWith("\n"),
            "Hero.attack() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );

        // 3. 行数・余分な改行のチェック (全2行出力 + 末尾改行1個 = 要素数3)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(3, prints.length,
            "Hero.attack() の出力行数が不正です!（全2行の出力になっているか、不要な改行が入っていないか確認してください）"
        );

        // 4. 各行のメッセージ検証
        assertEquals("勇者二郎は攻撃した！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("敵に5ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
    }       
}
