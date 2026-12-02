import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Call Main.main with no arguments
        Main.main(new String[0]);
        // Expected: Main returns normally without throwing; no persistent state is created.
        // Since there is no output or side effect, we only assert that no exception is thrown.
        // This test checks that the main method can execute without errors.
        // Derivation: main constructs a new Engine, may run a safe demo, and returns.
        // No IO, no System.exit, no exceptions by contract.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        // Call tick with Move.NONE
        engine.tick(Main.Move.NONE);
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
        // Derivation: Tick order moves paddle (NONE), moves ball to (5,3),
        // bottom check not triggered, wall/paddle not involved, brick at (5,3)
        // is hit and removed; +100 score; brick count becomes zero in same tick
        // where a removal occurred, so levelCleared=true; lives unchanged at 3.
    }

    @Test
    void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        // Call tick with Move.NONE
        engine.tick(Main.Move.NONE);
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false
        assertEquals(2, engine.getLives());
        assertEquals(0, engine.getScore());
        assertFalse(engine.isLevelCleared());
        // Derivation: Tick order moves paddle (NONE), moves ball from y=9 to y=10;
        // bottom loss branch triggers (ballY >= 10) before wall/paddle/brick logic;
        // lives decremented from 3 to 2; private reposition may occur but must not
        // call public reset() or modify lives/score/levelCleared; since no brick
        // removal happened, score remains 0 and levelCleared=false.
    }
}