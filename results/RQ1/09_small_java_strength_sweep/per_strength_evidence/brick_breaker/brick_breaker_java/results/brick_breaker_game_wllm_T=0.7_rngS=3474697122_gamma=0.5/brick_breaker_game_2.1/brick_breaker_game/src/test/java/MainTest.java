import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // No assertions needed as the main method should return normally without exceptions or IO
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and set up a deterministic collision scenario
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // One brick at (5, 3) with durability 1
        engine.setBall(5, 4, 0, -1); // Ball at (5, 4) with velocity (0, -1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Assert that the ball hit the brick, removed it, updated the score, and cleared the level
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after removing the only brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear bricks and set up a deterministic ball drop scenario
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Ball at (5, 9) with velocity (0, 1)
        engine.tick(Main.Move.NONE); // Perform one tick

        // Assert that the ball dropped, lives were decremented, and the level was not cleared
        assertEquals(0, engine.getScore(), "Score should remain 0 after the ball drops");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after the ball drops");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after the ball drops without hitting any bricks");
    }
}