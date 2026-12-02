import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No-IO demo path
        Main.main(new String[0]);
        // Main returns normally without an exception.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5, 4) with velocity (0, -1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Expected: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, engine.getScore(), "Score after hitting brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting brick");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5, 9) with velocity (0, 1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Expected: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop");
    }
}