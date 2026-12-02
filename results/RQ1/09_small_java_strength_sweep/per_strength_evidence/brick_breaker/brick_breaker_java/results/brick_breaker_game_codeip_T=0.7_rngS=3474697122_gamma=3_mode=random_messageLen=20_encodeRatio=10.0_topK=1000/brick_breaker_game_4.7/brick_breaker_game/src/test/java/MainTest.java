import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Executable Test Vector: testMainEntrypoint
    // 1. Fixture: none; use process entry only.
    // 2. Calls: A01 = public static void main(String[] args) with args = new String[0].
    // 3. Expected: returns normally without throwing; no persistent state is created.
    // 4. Derivation: main constructs a new Engine, may run a safe demo, and returns. No IO, no System.exit, no exceptions by contract.
    @Test
    void testMainEntrypoint() {
        Main.main(new String[0]);
        // Since the main method is safe and does nothing that can throw or mutate persistent state,
        // we only need to verify that no exceptions are thrown.
        assertTrue(true); // Placeholder; the test passing confirms the method completes normally.
    }

    // Executable Test Vector: testBrickHitScoresAndClearsLevel
    // 1. Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
    // 2. Calls: A02, A03, A05, A06(5,3,1), A04(5,4,0,-1), A07(Main.Move.NONE), then A08, A09, A10, A11.
    // 3. Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
    // 4. Derivation: Tick order moves paddle (NONE), moves ball to (5,3), bottom check not triggered, wall/paddle not involved, brick at (5,3) is hit and removed; +100 score; brick count becomes zero in same tick where a removal occurred, so levelCleared=true; lives unchanged at 3.
    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        engine.tick(Main.Move.NONE);

        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    // Executable Test Vector: testBallDropDecrementsLives
    // 1. Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
    // 2. Calls: A02, A03, A05, A04(5,9,0,1), A07(Main.Move.NONE), then A08, A09, A10.
    // 3. Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
    // 4. Derivation: Tick order moves paddle (NONE), moves ball from y=9 to y=10; bottom loss branch triggers (ballY >= 10) before wall/paddle/brick logic; lives decremented from 3 to 2; private reposition may occur but must not call public reset() or modify lives/score/levelCleared; since no brick removal happened, score remains 0 and levelCleared=false.
    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        engine.tick(Main.Move.NONE);

        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertFalse(engine.isLevelCleared());
    }
}