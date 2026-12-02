import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // This test ensures that Main.main() returns normally without any exceptions or IO actions.
        Main.main(new String[0]);
        // No assertions needed as the main method should simply exit cleanly without exceptions.
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Setup: Create an engine instance, reset it, add one brick, set ball position, and prepare to tick.
        Main.Engine engine = new Main.Engine();
        engine.reset();                      // Initialize a new game state.
        engine.clearBricks();              // Ensure no existing bricks.
        engine.addBrick(5, 3, 1);          // Place a single brick at (5, 3) with durability 1.
        engine.setBall(5, 4, 0, -1);         // Position ball directly above brick (5, 4).

        // Execute: Call tick() with no movement.
        engine.tick(Main.Move.NONE);         // Perform one tick.

        // Verify: Check that the score increased correctly.
        assertEquals(100, engine.getScore(), "Score after hitting the brick should be 100.");
        
        // Verify: Check that the number of lives remained unchanged.
        assertEquals(3, engine.getLives(), "Lives after hitting the brick should remain at 3.");

        // Verify: Check that the level is cleared after removing the only brick.
        assertEquals(true, engine.isLevelCleared(), "The level should be cleared after hitting the only brick.");
        
        // Verify: Check that there are no bricks left on the board.
        assertEquals(0, engine.getBrickCount(), "There should be zero bricks left after hitting the only brick.");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Setup: Create an engine instance, reset it, clear any existing bricks, set ball position, and prepare to tick.
        Main.Engine engine = new Main.Engine();
        engine.reset();                      // Initialize a new game state.
        engine.clearBricks();              // Ensure no existing bricks.
        engine.setBall(5, 9, 0, 1);          // Position ball at the bottom (5, 9) ready to drop down.

        // Execute: Call tick() with no movement.
        engine.tick(Main.Move.NONE);         // Perform one tick.

        // Verify: Check that the score remained unchanged.
        assertEquals(0, engine.getScore(), "Score after losing a life by dropping the ball should remain at 0.");
        
        // Verify: Check that the number of lives decremented exactly once.
        assertEquals(2, engine.getLives(), "Lives after losing a life by dropping the ball should be 2.");
        
        // Verify: Check that the level is not cleared as no bricks were present.
        assertEquals(false, engine.isLevelCleared(), "The level should not be cleared as no bricks were present when the ball dropped.");
        
        // Verify: Check that there are no bricks left on the board.
        assertEquals(0, engine.getBrickCount(), "There should be zero bricks left as no bricks were added initially.");
    }
}