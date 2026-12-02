import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Calls: A01 = public static void main(String[] args) with args = new String[0].
        // Expected: returns normally without throwing; no persistent state is created.
        // Derivation: main constructs a new Engine, may run a safe demo, and returns. No IO, no System.exit, no exceptions by contract.

        Main.main(new String[0]);
        // No assertions needed as the method should simply execute without exceptions.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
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
        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain at 3 after hitting brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the only brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        // Calls: A02, A03, A05, A04(5,9,0,1), A07(Main.Move.NONE), then A08, A09, A10.
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        // Derivation: Tick order moves paddle (NONE), moves ball from y=9 to y=10; bottom loss branch triggers (ballY >= 10) before wall/paddle/brick logic; lives decremented from 3 to 2; private reposition may occur but must not call public reset() or modify lives/score/levelCleared; since no brick removal happened, score remains 0 and levelCleared=false.

        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        engine.tick(Main.Move.NONE);
        assertEquals(0, engine.getScore(), "Score should remain at 0 after ball hits bottom");
        assertEquals(2, engine.getLives(), "Lives should be 2 after a single bottom-crossing");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after no brick is removed");
    }
}