import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Execute the main method
        Main.main(new String[0]);
        // No assertion needed as main should complete without exceptions
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Arrange
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Act
        engine.tick(Main.Move.NONE);

        // Assert
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting a brick");
        assertTrue(engine.isLevelCleared(), "Level should be cleared after hitting the last brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Arrange
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Act
        engine.tick(Main.Move.NONE);

        // Assert
        assertEquals(2, engine.getLives(), "Lives should be 2 after dropping the ball");
        assertEquals(0, engine.getScore(), "Score should remain 0 after dropping the ball");
        assertFalse(engine.isLevelCleared(), "Level should not be cleared after dropping the ball");
    }
}