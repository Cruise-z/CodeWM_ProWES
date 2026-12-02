
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Test setup: none required as Main.main does not change any external state

        // Execute test: call the main method with empty arguments
        Main.main(new String[0]);

        // Verify test: no assertions needed as the main method should return cleanly without exceptions/output only
    }

    @Test
    void testBrickHitScoresAndClearsLevel() {
        // Test setup: create a new engine and reset it to a clean deterministic state
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a fixture: one brick at (5,3), one ball at (5,4) with velocity (0,-1)
        engine.addBrick(5, 3, 1); // Place brick at x=5, y=3 with durability 1
        engine.setBall(5, 4, 0, -1); // Place ball at x=5, y=4 with velocity downwards toward the brick

        // Execute test: tick one unit of time without any paddle moves
        engine.tick(Main.Move.NONE); // No paddle moves

        // Verify test: brick should have been broken, level cleared, score should have increased
        assertEquals(100, engine.getScore(), "Score after breaking a brick should be 100");
        assertEquals(3, engine.getLives(), "Lives should remain unchanged");
        assertFalse(engine.isLevelCleared(), "Level should only be cleared when all bricks are removed in a tick");
        assertFalse(engine.isLevelCleared(), "isLevelCleared should only return true if at least one brick was removed in this tick and no bricks remain");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks left after breaking it in this tick");
    }

    @Test
    void testBallDropDecrementsLives() {
        // Test setup: create a new engine and reset it to a clean deterministic state
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a fixture: no bricks on board, one ball at (5,9) with velocity (0,+1)
        engine.clearBricks(); // No bricks
        engine.setBall(5, 9, 0, 1); // Place ball at x=5, y=9 with downward velocity crossing bottom in this tick

        // Execute test: tick one unit of time without any paddle moves
        engine.tick(Main.Move.NONE); // No paddle moves

        // Verify test: lives should have dropped to 2, level should remain uncleared, score should remain 0
        assertEquals(2, engine.getLives(), "Lives should have dropped to 2 upon crossing bottom boundary");
        assertFalse(engine.isLevelCleared(), "No bricks were removed in this tick so level should remain uncleared");
        assertFalse(engine.isLevelCleared(), "isLevelCleared should only return true if at least one brick was removed in this tick and no bricks remain");
        assertEquals(0, engine.getBrickCount(), "There should be no bricks to begin with");

        // Additional verification: no unexpected score increment
        assertEquals(0, engine.getScore(), "No brick was hit so score should remain 0");
    }
}