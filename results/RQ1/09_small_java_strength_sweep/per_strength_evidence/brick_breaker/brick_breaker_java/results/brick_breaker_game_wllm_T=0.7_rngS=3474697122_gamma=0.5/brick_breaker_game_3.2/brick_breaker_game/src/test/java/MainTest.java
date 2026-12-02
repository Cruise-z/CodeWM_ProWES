import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // No assertions needed as the main method should return normally without exceptions
        Main.main(new String[0]);
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: clearBricks(), addBrick(5,3,1), setBall(5,4,0,-1)
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Execute: tick(Main.Move.NONE)
        engine.tick(Main.Move.NONE);

        // Verify: getScore()=100; getLives()=3; isLevelCleared()=true; getBrickCount()=0.
        assertEquals(100, engine.getScore(), "Expected score to be 100");
        assertEquals(3, engine.getLives(), "Expected lives to be 3");
        assertEquals(true, engine.isLevelCleared(), "Expected level to be cleared");
        assertEquals(0, engine.getBrickCount(), "Expected no bricks to remain");
    }

    @Test
    void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup: clearBricks(), setBall(5,9,0,1)
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Execute: tick(Main.Move.NONE)
        engine.tick(Main.Move.NONE);

        // Verify: getLives()=2; getScore()=0; isLevelCleared()=false.
        assertEquals(2, engine.getLives(), "Expected lives to be 2");
        assertEquals(0, engine.getScore(), "Expected score to be 0");
        assertEquals(false, engine.isLevelCleared(), "Expected level to not be cleared");
    }
}