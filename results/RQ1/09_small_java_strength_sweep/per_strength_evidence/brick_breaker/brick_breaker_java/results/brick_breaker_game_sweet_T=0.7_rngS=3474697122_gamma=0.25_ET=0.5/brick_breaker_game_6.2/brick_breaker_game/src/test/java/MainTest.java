import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main completes successfully without exceptions.
        Main.main(new String[0]);
        // No assertions needed. Just ensure that the main method does not throw
        // an exception when it exits naturally.
    }

    @Test
    public void testBrickHitScoresAndClearsLevel() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a brick that the ball will hit.
        engine.clearBricks();
        engine.addBrick(5, 3, 1); // Place a brick at (5,3) with durability 1.

        // Position the ball at (5,4) with velocity (0,-1)
        engine.setBall(5, 4, 0, -1);

        // Perform exactly one tick: no move (Move.NONE) should result in a collision between the ball and the brick.
        engine.tick(Main.Move.NONE);

        // After hitting the brick: check the state:
        // - score should have increased by 100 points (+100 * durability 1)
        // - all bricks should have been destroyed -> level cleared == true
        // - paddle position, number of bricks should match expected numbers
        assertEquals(100, engine.getScore(), "Score after destroying single brick should be 100");
        assertEquals(3, engine.getLives(), "No brick destruction, hence remaining lives should stay equal to 3");
        assertEquals(true, engine.isLevelCleared(), "Last brick destroyed -> level cleared == true");
        assertEquals(0, engine.getBrickCount(), "No brick should remain");
    }

    @Test
    public void testBallDropDecrementsLives() {
        Main.Engine engine = new Main.Engine();
        engine.reset();

        // Setup a world WITHOUT bricks
        engine.clearBricks();

        // Position the ball at the edge where it falls through on the next step, (5,9) with velocity (0,1)
        engine.setBall(5, 9, 0, 1);

        // Perform exactly one tick: no move (Move.NONE) should result in a collision between the ball and the ground below the board.
        engine.tick(Main.Move.NONE);

        // After hitting the ground below the board:
        // - score should stay equal (no bricks were involved), 0 points gained
        // - a life is taken away (one less life)
        // - paddle position, number of bricks should match expected numbers
        // - nothing destroyed -> level cleared == false
        assertEquals(0, engine.getScore(), "No brick destruction, hence points should stay equal to 0");
        assertEquals(2, engine.getLives(), "A live has been lost (no ball was retained), 2 remains out of 3");
        assertEquals(false, engine.isLevelCleared(), "No brick destroyed -> level cleared == false");
        assertEquals(0, engine.getBrickCount(), "No brick should remain, though irrelevant as none had originally been placed");
    }
}