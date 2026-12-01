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
public class ClericTest {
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
        Cleric c = new Cleric("吾郎", 100, 10);

        // assertion
        assertTrue(c instanceof Character,"ClericクラスはCharacterを継承していません!");
        
        Field [] fields = c.getClass().getDeclaredFields();
        for (Field fld : fields) {
            if ("name".equals(fld.getName()) && fld.getType() == String.class) {
                fail("Clericクラスで「String name;」を宣言してはいけません!（理由がわからない場合は教員に相談しましょう）");
            }
            if ("hp".equals(fld.getName()) && fld.getType() == int.class) {
                fail("Clericクラスで「int hp;」を宣言してはいけません!（理由がわからない場合は教員に相談しましょう）");
            }
        }
    }

    @Test
    public void testConstructor()
    {
        // action
        Cleric c = new Cleric("吾郎", 103, 17);

        // assertion
        assertEquals("吾郎", c.name,"Clericクラスのコンストラクタでnameの初期化が不正です!");
        assertEquals(103, c.hp,"Clericクラスのコンストラクタでhpの初期化が不正です!");
        assertEquals(17, c.mp,"Clericクラスのコンストラクタでmpの初期化が不正です!");
    }

    @Test
    public void testAttack()
    {
        // action
        Cleric c = new Cleric("二郎", 148, 10);
        Slime m = new Slime('A');
        c.attack(m);

        // 1. ダメージ計算の検証（Slimeの初期HP 18 から 1 減算されて 17 になるか）
        assertEquals(17, m.hp, "Cleric.attack() の hp 処理（1ダメージ）が不正です!");
        
        String rawOutput = bos.toString().replace("\r\n", "\n");
        
        // 2. 末尾改行のチェック (print ではなく println の使用を強制)
        assertTrue(rawOutput.endsWith("\n"),
            "Cleric.attack() の出力末尾に改行がありません! print ではなく println を使用しているか確認してください。"
        );
        
        // 3. 行数・余分な改行のチェック (全2行出力 + 末尾改行1個 = 要素数3)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(3, prints.length,
            "Cleric.attack() の出力行数が不正です!（全2行の出力になっているか、不要な改行が入っていないか確認してください）"
        );

        // 4. 各行のメッセージ検証
        assertEquals("聖職者二郎は攻撃した！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("敵に1ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
    }
}
