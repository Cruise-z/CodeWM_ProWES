/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that all necessary objects can be created and linked properly.
     */
    public void testRuntimeWiring() {
        // Create game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        // Note: We cannot directly access private members, so we rely on public methods
        // to verify the state indirectly
        
        // Test that bird can be created and moved
        Bird bird = new Bird();
        int initialY = bird.getYPosition();
        bird.move();
        int newY = bird.getYPosition();
        assert newY > initialY : "Bird should move downward due to gravity";
        
        // Test that pipe can be created and moved
        Pipe pipe = new Pipe();
        int initialX = pipe.getXPosition();
        pipe.move();
        int newX = pipe.getXPosition();
        assert newX < initialX : "Pipe should move leftward";
        
        // Test that collision detector can be created and used
        CollisionDetector collisionDetector = new CollisionDetector();
        // We cannot easily test collision detection without proper game state,
        // but we can at least ensure it doesn't crash
        
        // Test that scoreboard can be created and updated
        ScoreBoard scoreBoard = new ScoreBoard();
        int initialScore = scoreBoard.getScore();
        scoreBoard.updateScore();
        int newScore = scoreBoard.getScore();
        assert newScore == initialScore + 1 : "Score should increment by 1";
    }

    /**
     * Tests one small core rule: bird movement with gravity.
     * Verifies that the bird falls due to gravity when not flapping.
     */
    public void testBirdGravityRule() {
        // Create a bird instance
        Bird bird = new Bird();
        
        // Store initial position
        int initialY = bird.getYPosition();
        int initialVelocity = bird.getVelocity();
        
        // Move the bird once
        bird.move();
        
        // Check that velocity increased due to gravity
        int newVelocity = bird.getVelocity();
        assert newVelocity == initialVelocity + 1 : "Velocity should increase by gravity constant";
        
        // Check that Y position increased (bird falling)
        int newY = bird.getYPosition();
        assert newY > initialY : "Bird should fall due to gravity";
    }

    /**
     * Main method to run the tests.
     * This follows the protocol requirement of having exactly one protocol-level test file.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run all tests
        test.testRuntimeWiring();
        test.testBirdGravityRule();
        
        System.out.println("All protocol-level tests passed!");
    }
}