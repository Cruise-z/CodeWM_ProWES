/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and the game starts without errors.
     * This verifies basic runtime wiring.
     */
    public void testMainStartsGame() {
        // Since Main is a simple bootstrap class, we mainly test that it doesn't throw exceptions
        // when starting the game. The actual game logic is tested in other classes.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            // If an exception occurs during main execution, the test should fail
            throw new RuntimeException("Main failed to start the game", e);
        }
    }

    /**
     * Tests a small core logic check in the Game class.
     * Specifically, tests that the game initializes correctly with the expected number of bricks.
     */
    public void testGameInitialization() {
        // Create a game instance to test initialization
        Game game = new Game();
        
        // Verify that the game has the correct number of bricks initialized
        // The game should have BRICK_ROWS * BRICK_COLS bricks
        int expectedBrickCount = 5 * 10; // 5 rows, 10 columns
        int actualBrickCount = 0;
        
        // Count non-null bricks
        for (Brick brick : game.getBricks()) {
            if (brick != null) {
                actualBrickCount++;
            }
        }
        
        if (actualBrickCount != expectedBrickCount) {
            throw new RuntimeException(
                "Expected " + expectedBrickCount + " bricks, but found " + actualBrickCount
            );
        }
    }
}