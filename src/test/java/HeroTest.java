import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

/**
 * 課題 11-1 (改訂版) Hero クラス カプセル化単体テスト
 * 
 * @version (20220608)
 * @version (20261202) revised for bitmask modifier check, return type verification, and hardcode prevention
 */
public class HeroTest {

    /**
     * name および hp フィールドが private 宣言されているかの検証
     */
    @Test
    public void testPrivate() {
        try {
            Field name = Hero.class.getDeclaredField("name");
            Field hp = Hero.class.getDeclaredField("hp");

            assertTrue(Modifier.isPrivate(name.getModifiers()),
                "Heroクラスのフィールド name が private 宣言されていません!");
            assertTrue(Modifier.isPrivate(hp.getModifiers()),
                "Heroクラスのフィールド hp が private 宣言されていません!");
        } catch (NoSuchFieldException e) {
            fail("Heroクラスのフィールドとして name または hp が定義されていません!");
        }
    }

    /**
     * public void setName(String) の定義および動作検証
     */
    @Test
    public void testSetName() {
        try {
            Hero h = new Hero();
            Method setName = Hero.class.getMethod("setName", String.class);
            assertEquals(void.class, setName.getReturnType(),
                "Heroクラスの setName() の戻り値型は void にしてください!");

            setName.invoke(h, "ソウタ");

            Field name = Hero.class.getDeclaredField("name");
            name.setAccessible(true);
            assertEquals("ソウタ", name.get(h), "setName() でのフィールド name への代入処理が不正です!");
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド name が定義されていません!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに setName(String 変数名) が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの setName() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("setName() の実行中に例外が発生しました: " + ite.getCause());
        }
    }

    /**
     * public void setHp(int) の定義および動作検証
     */
    @Test
    public void testSetHp() {
        try {
            Hero h = new Hero();
            Method setHp = Hero.class.getMethod("setHp", int.class);
            assertEquals(void.class, setHp.getReturnType(),
                "Heroクラスの setHp() の戻り値型は void にしてください!");

            setHp.invoke(h, 120);

            Field hp = Hero.class.getDeclaredField("hp");
            hp.setAccessible(true);
            assertEquals(120, hp.get(h), "setHp() でのフィールド hp への代入処理が不正です!");
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド hp が定義されていません!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに setHp(int 変数名) が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの setHp() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("setHp() の実行中に例外が発生しました: " + ite.getCause());
        }
    }

    /**
     * public String getName() の定義・戻り値型および動作検証（初期値 + 変更後）
     */
    @Test
    public void testGetName() {
        try {
            Hero h = new Hero();
            Method getName = Hero.class.getMethod("getName");
            assertEquals(String.class, getName.getReturnType(),
                "Heroクラスの getName() の戻り値型は String にしてください!");

            // 初期値の取得検証
            assertEquals("??", getName.invoke(h), "getName() の初期値の戻り値が不正です!");

            // フィールド変更後の取得検証（固定値 return "??" のハードコード防止）
            Field name = Hero.class.getDeclaredField("name");
            name.setAccessible(true);
            name.set(h, "ソウタ");
            assertEquals("ソウタ", getName.invoke(h), "getName() がフィールド name の現在の値を返していません!");
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド name が定義されていません!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに getName() が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの getName() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("getName() の実行中に例外が発生しました: " + ite.getCause());
        }
    }

    /**
     * public int getHp() の定義・戻り値型および動作検証（初期値 + 変更後）
     */
    @Test
    public void testGetHp() {
        try {
            Hero h = new Hero();
            Method getHp = Hero.class.getMethod("getHp");
            assertEquals(int.class, getHp.getReturnType(),
                "Heroクラスの getHp() の戻り値型は int にしてください!");

            // 初期値の取得検証
            assertEquals(0, getHp.invoke(h), "getHp() の初期値の戻り値が不正です!");

            // フィールド変更後の取得検証（固定値 return 0 のハードコード防止）
            Field hp = Hero.class.getDeclaredField("hp");
            hp.setAccessible(true);
            hp.set(h, 120);
            assertEquals(120, getHp.invoke(h), "getHp() がフィールド hp の現在の値を返していません!");
        } catch (NoSuchFieldException nsfe) {
            fail("Heroクラスにフィールド hp が定義されていません!");
        } catch (NoSuchMethodException nsme) {
            fail("Heroクラスに getHp() が定義されていない、もしくは public 宣言されていません!");
        } catch (IllegalAccessException iae) {
            fail("Heroクラスの getHp() が public 宣言されていません!");
        } catch (InvocationTargetException ite) {
            fail("getHp() の実行中に例外が発生しました: " + ite.getCause());
        }
    }
}