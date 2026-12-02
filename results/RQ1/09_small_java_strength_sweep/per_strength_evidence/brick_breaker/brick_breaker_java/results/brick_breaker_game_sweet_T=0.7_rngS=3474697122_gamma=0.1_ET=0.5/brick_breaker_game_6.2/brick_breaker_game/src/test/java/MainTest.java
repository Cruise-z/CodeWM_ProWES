import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which should run a safe demo and return normally without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Fixture: one brick at (5,3), ball at (5,4) with velocity (0,-1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Execute one tick
        engine.tick(Main.Move.NONE);

        // Verify the expected score, lives, level cleared state, and brick count
        assertEquals(100, engine.getScore(), "Score should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain 3");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Fixture: no bricks, ball at (5,9) with velocity (0,+1)
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Execute one tick
        engine.tick(Main.Move.NONE);

        // Verify the expected score, lives, and level cleared state
        assertEquals(0, engine.getScore(), "Score should remain 0");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared");
    }
}