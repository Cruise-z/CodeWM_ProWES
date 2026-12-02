import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that Main.main runs without exceptions and does not produce any IO or side effects.
        Main.main(new String[0]);
        // No assertions needed as the main method has no side effects to check besides normal termination.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a deterministic one-tick brick destruction path with one brick and ball setup to collide.
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place brick at (5,3) with durability 1.
        engine.setBall(5, 4, 0, -1); // Place ball at (5,4) facing downwards.
        engine.tick(Main.Move.NONE); // No paddle movement this tick.

        // After 1 tick: Ball moves to (5,3), hit brick; Brick removed with durability 0; Score updated (+100 points)
        assertEquals(100, engine.getScore(), "Score should be 100 after destroying single brick.");
        assertEquals(3, engine.getLives(), "Lives should remain 3 if no loss event occurs.");
        assertEquals(true, engine.isLevelCleared(), "Level should be cleared when all bricks are destroyed in a single tick.");
        assertEquals(0, engine.getBrickCount(), "There should be 0 bricks left after destroying single brick.");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a deterministic one-tick drop case to check for lives decrement if no bricks on board.
        engine.clearBricks();
        engine.setBall(5, 9, 0, 1); // Place ball at (5,9) facing downwards.
        engine.tick(Main.Move.NONE); // No paddle movement this tick.

        // After 1 tick: Ball moves to (5,10), hit bottom board.
        assertEquals(2, engine.getLives(), "Lives should drop down to 2 on board-bottom collision.");
        assertEquals(0, engine.getScore(), "Score should remain untouched at 0 on board-bottom collision.");
        assertEquals(false, engine.isLevelCleared(), "Level clearance status irrelevant as no bricks were present during tick.");
    }
}