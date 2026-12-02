import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[0]);
        // Verify that Main.main returns normally without exceptions. Since there are no states to check after main,
        // we confirm with just letting the main complete execution gracefully.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Place brick at (5,3) with durability 1
        engine.addBrick(5, 3, 1);

        // Place ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform one tick with no additional movement
        engine.tick(Main.Move.NONE);

        // Verify:
        // - Score incremented by 100
        // - Lives remain unchanged at 3
        // - LevelCleared set to true
        // - Brick count reduced to 0
        assertEquals(100, engine.getScore());
        assertEquals(3, engine.getLives());
        assertEquals(true, engine.isLevelCleared());
        assertEquals(0, engine.getBrickCount());
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Clear any initial bricks just to ensure that they have no effect
        engine.clearBricks();

        // Place ball at (5,9) with velocity (0,1)
        engine.setBall(5, 9, 0, 1);

        // Perform one tick with no additional movement
        engine.tick(Main.Move.NONE);

        // Verify:
        // - Lives decrement from 3 to 2
        // - Score remains 0
        // - LevelCleared remains false
        assertEquals(0, engine.getScore());
        assertEquals(2, engine.getLives());
        assertEquals(false, engine.isLevelCleared());
    }
}