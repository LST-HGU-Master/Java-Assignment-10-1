import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
/**
 * @version (20220605)
 * @version (20261201) revised for lifecycle management, safe main invocation, and strict output validation
 **/
public class ProgA1Test {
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
    public void testMain()
    {
        // action
        ProgA1.main(new String[]{});

        // assertion
        String rawOutput = bos.toString().replace("\r\n", "\n");
        
        // 1. 末尾改行のチェック (print ではなく println の使用を強制)
        assertTrue(rawOutput.endsWith("\n"),
            "ProgA1.main() の出力末尾に改行がありません! 各行の出力直後に改行（println）を入れているか確認してください。"
        );
        
        // 2. 行数・余分な改行のチェック (全7行出力 + 末尾改行1個 = 要素数8)
        String[] prints = rawOutput.split("\n", -1);
        assertEquals(8, prints.length,
            "ProgA1.main() の出力行数が不正です!（全7行の出力になっているか、不要な改行が入っていないか確認してください）"
        );
        
        // 3. 各行のメッセージ検証
        assertEquals("勇者工太は攻撃した！", prints[0], "1行目の出力メッセージが正しくありません!");
        assertEquals("敵に5ポイントのダメージをあたえた！", prints[1], "2行目の出力メッセージが正しくありません!");
        assertEquals("聖職者ホーリーは攻撃した！", prints[2], "3行目の出力メッセージが正しくありません!");
        assertEquals("敵に1ポイントのダメージをあたえた！", prints[3], "4行目の出力メッセージが正しくありません!");
        assertEquals("スライムAは逃げ出した！(HP:12)", prints[4], "5行目の出力メッセージが正しくありません!");
        assertEquals("ホーリーは逃げ出した。", prints[5], "6行目の出力メッセージが正しくありません!");
        assertEquals("最終HPは15でした。", prints[6], "7行目の出力メッセージが正しくありません!");
    }
}