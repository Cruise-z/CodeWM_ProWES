
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, use process entry point only.
        // Calls: Main.main(String[] args) with args = new String[0].
        // Expected: Main returns normally without throwing an exception.
        // Derivation: Main.main constructs a new Engine, may run a safe demo, and returns without doing IO or exiting.

        try {
            Main.main(new String[0]);
        } catch (Exception e) {
            fail("Main.main throws an exception: " + e.getMessage(), e);
        }
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: Fresh Engine; call reset(); clearBricks(); addBrick(5, 3, 1); setBall(5, 4, 0, -1).
        // Calls: Engine(), reset(), clearBricks(), addBrick(5, 3, 1), setBall(5, 4, 0, -1), tick(Move.NONE),
        //        then getScore(), getLives(), isLevelCleared(), getBrickCount().
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        // Derivation: Tick order moves paddle (NONE), moves ball to (5, 3), bottom check not triggered, wall/paddle not involved,
        // brick at (5, 3) is hit and removed; +100 score; brick count becomes zero in same tick where a removal occurred, so
        // levelCleared=true; lives unchanged at 3.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives after hitting brick should be unchanged");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after hitting last brick in this tick");
        assertEquals(0, engine.getBrickCount(), "Number of bricks after hitting last brick should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: Fresh Engine; call reset(); clearBricks(); setBall(5, 9, 0, 1).
        // Calls: Engine(), reset(), clearBricks(), setBall(5, 9, 0, 1), tick(Move.NONE),
        //        then getScore(), getLives(), isLevelCleared().
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        // Derivation: Tick order moves paddle (NONE), moves ball from y=9 to y=10; bottom loss branch triggers (ballY >= 10)
        // before wall/paddle/brick logic; lives decremented from 3 to 2; private reposition may occur but must not call reset()
        // or modify lives/score/levelCleared; since no brick removal happened, score remains 0 and levelCleared=false.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore(), "Score after ball crossing bottom boundary should be unchanged");
        assertEquals(2, engine.getLives(), "Lives after ball crossing bottom boundary should be decremented from 3 to 2");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared after ball crossing bottom boundary without removing bricks");
    }
}