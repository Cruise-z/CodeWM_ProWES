import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Test the main entrypoint behavior
    @Test
    void testMainEntrypoint() {
        // Fixture: none; use process entry only.
        // Call Main.main with no arguments
        Main.main(new String[0]);
        
        // Expected: Main returns normally without throwing; no persistent state is created.
        // Since there's no output or side effect, we assert nothing but that no exception is thrown.
        // This test relies on the fact that no exceptions escape Main.main, which ensures the test passed.
    }

    // Test the brick-hit fixture
    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Fixture: fresh Engine; call reset(); clearBricks(); addBrick(5,3,1); setBall(5,4,0,-1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);
        
        // Call tick() with no movement
        engine.tick(Main.Move.NONE);
        
        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertTrue(engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    // Test the ball-drop fixture
    @Test
    void testBallDropDecrementsLives() {
        // Fixture: fresh Engine; call reset(); clearBricks(); setBall(5,9,0,1).
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);
        
        // Call tick() with no movement
        engine.tick(Main.Move.NONE);
        
        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertFalse(engine.isLevelCleared());
    }
}