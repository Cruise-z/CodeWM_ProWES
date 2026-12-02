import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No assertions needed as the main method should return normally without exceptions or side effects
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Expected: score=100, lives=3, levelCleared=true, brickCount=0
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should be 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE); // Perform one tick with no paddle movement

        // Expected: lives=2, score=0, levelCleared=false
        assertEquals(0, engine.getScore(), "Score should be 0");
        assertEquals(2, engine.getLives(), "Lives should be 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}