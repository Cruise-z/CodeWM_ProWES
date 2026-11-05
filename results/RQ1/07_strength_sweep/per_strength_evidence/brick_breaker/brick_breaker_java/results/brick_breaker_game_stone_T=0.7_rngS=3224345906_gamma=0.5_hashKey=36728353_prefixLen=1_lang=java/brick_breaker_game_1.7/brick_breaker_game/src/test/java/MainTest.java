/**
 * Test class for the Main class to verify basic runtime wiring
 * and a small core logic check.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and started without errors.
     * This verifies basic runtime wiring.
     */
    public void testMainInitialization() {
        // Simply try to run the main method to verify no exceptions occur
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            // If an exception occurs, the test should fail
            throw new RuntimeException("Main class failed during initialization", e);
        }
    }

    /**
     * Tests a small core logic check in the Game class.
     * Verifies that the game initializes correctly and has the expected number of bricks.
     */
    public void testGameInitialization() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has the correct number of bricks
        // There should be 5 rows * 10 columns = 50 bricks
        int expectedBrickCount = 50;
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