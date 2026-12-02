
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes without exceptions.
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // This test checks that hitting a brick scores 100 points and clears the level.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Add a brick at (5,3) with durability 1
        engine.setBall(5, 4, 0, -1); // Place the ball at (5,4) with velocity (0,-1)
        engine.tick(Main.Move.NONE); // Advance one tick with no paddle move
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting the brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting the brick.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after removing the last brick.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after clearing the level.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // This test checks that the ball dropping below the board decrements lives without clearing the level.
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place the ball at (5,9) with velocity (0,+1)
        engine.tick(Main.Move.NONE); // Advance one tick with no paddle move
        assertEquals(2, engine.getLives(), "Lives should be 2 after the ball drops below the board.");
        assertEquals(0, engine.getScore(), "Score should remain 0 after the ball drops below the board.");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared when lives are decremented without breaking bricks.");
    }
}