import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main returns normally without throwing an exception.
        Main.main(new String[0]);
        // Since Main.main does not return anything and performs no IO or exceptions, we can't assert much.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        // Setup the fixture for a brick hit scenario
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.addBrick(5, 3, 1);
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assert the expected results
        assertEquals(100, engine.getScore(), "Score should be 100 after hitting a brick");
        assertEquals(3, engine.getLives(), "Lives should remain 3 after hitting a brick");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared after hitting the only brick");
        assertEquals(0, engine.getBrickCount(), "Brick count should be 0 after hitting the only brick");
    }

    @Test
    public void testBallDropDecrementsLives() {
        // Setup the fixture for a ball drop scenario
        Main.Engine engine = new Main.Engine();
        engine.reset();
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no paddle movement
        engine.tick(Main.Move.NONE);

        // Assert the expected results
        assertEquals(0, engine.getScore(), "Score should remain 0 after ball drop");
        assertEquals(2, engine.getLives(), "Lives should be decremented to 2 after ball drop");
        assertEquals(false, engine.isLevelCleared(), "Level should not be cleared after ball drop without hitting bricks");
    }
}