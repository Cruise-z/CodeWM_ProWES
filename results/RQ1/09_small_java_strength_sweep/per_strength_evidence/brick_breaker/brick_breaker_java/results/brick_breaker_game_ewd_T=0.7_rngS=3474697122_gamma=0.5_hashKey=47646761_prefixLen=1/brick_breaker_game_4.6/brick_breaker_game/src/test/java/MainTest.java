
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainEntrypoint() {
        A01();
        // Assert that Main.main completes without exceptions
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        A02(); // new Engine()
        A03(); // reset()
        A05(); // clearBricks()
        A06(); // addBrick(5, 3, 1)
        A04(); // setBall(5, 4, 0, -1)
        A07(); // tick(Main.Move.NONE)

        assertEquals(100, A08()); // getScore() == 100
        assertEquals(3, A09());    // getLives() == 3
        assertTrue(A10());        // isLevelCleared() == true
        assertEquals(0, A11());     // getBrickCount() == 0
    }

    @Test
    void testBallDropDecrementsLives() {
        A02(); // new Engine()
        A03(); // reset()
        A05(); // clearBricks()
        A04(); // setBall(5, 9, 0, 1)
        A07(); // tick(Main.Move.NONE)

        assertEquals(0, A08());  // getScore() == 0
        assertEquals(2, A09());  // getLives() == 2
        assertFalse(A10());     // isLevelCleared() == false
    }

    // API Declarations for Test-to-API Binding
    void A01() {
        Main.main(new String[0]);
    }

    Main.Engine A02() {
        return new Main.Engine();
    }

    void A03() {
        A02().reset();
    }

    void A04(int x, int y, int vx, int vy) {
        A02().setBall(x, y, vx, vy);
    }

    void A05() {
        A02().clearBricks();
    }

    void A06(int x, int y, int durability) {
        A02().addBrick(x, y, durability);
    }

    void A07(Main.Move move) {
        A02().tick(move);
    }

    int A08() {
        return A02().getScore();
    }

    int A09() {
        return A02().getLives();
    }

    boolean A10() {
        return A02().isLevelCleared();
    }

    int A11() {
        return A02().getBrickCount();
    }
}