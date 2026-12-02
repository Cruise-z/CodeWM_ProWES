import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

## src/test/java/MainTest.java
public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Call: A01 = public static void main(String[] args) with args = new String[0].
        // Expected: returns normally without throwing; no persistent state is created.
        // Derivation: main constructs a new Engine, may run a safe demo, and returns. No IO, no System.exit, no exceptions by contract.
        Main.main(new String[0]);
        // No assertion needed; the test just ensures that main completes normally.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Calls: A02, A03, A05, A06(5,3,1), A04(5,4,0,-1), A07(Main.Move.NONE), then A08, A09, A10, A11.
        engine.tick(Main.Move.NONE);

        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Calls: A02, A03, A05, A04(5,9,0,1), A07(Main.Move.NONE), then A08, A09, A10.
        engine.tick(Main.Move.NONE);

        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertFalse(engine.isLevelCleared());
    }
}