
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, use process entry only.
        // Calls: A01 = public static void main(String[] args) with args = new String[0].
        // Expected: Main returns normally without throwing.
        // Derivation: Main constructs a new Engine, may run a safe demo, and returns.

        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            fail("Main should return normally without throwing an exception.", e);
        }
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        // Calls: A02, A03, A05, A06(5,3,1), A04(5,4,0,-1), A07(Main.Move.NONE), then A08, A09, A10, A11.
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        // Derivation: Tick order moves paddle (NONE), moves ball to (5,3), bottom check not triggered, wall/paddle not involved, brick at (5,3) is hit and removed; +100 score; brick count becomes zero in same tick where a removal occurred, so levelCleared=true; lives unchanged at 3.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after hitting the brick.");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        // Calls: A02, A03, A05, A04(5,9,0,1), A07(Main.Move.NONE), then A08, A09, A10.
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        // Derivation: Tick order moves paddle (NONE), moves ball from y=9 to y=10; bottom loss branch triggers (ballY >= 10) before wall/paddle/brick logic; lives decremented from 3 to 2; private reposition may occur but must not call public reset() or modify lives/score/levelCleared; since no brick removal happened, score remains 0 and levelCleared=false.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score should be 0 after ball drops.");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drops.");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared after ball drops.");
    }
}