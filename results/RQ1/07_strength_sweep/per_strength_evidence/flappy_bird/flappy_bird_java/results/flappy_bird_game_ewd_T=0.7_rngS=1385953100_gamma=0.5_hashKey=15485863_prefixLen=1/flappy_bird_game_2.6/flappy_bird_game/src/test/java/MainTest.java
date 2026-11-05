/**
 * Protocol-level test for the Flappy Bird game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be initialized and started without exceptions.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getBird() != null : "Bird should be initialized";
        assert game.getPipes() != null : "Pipes should be initialized";
        assert game.getCollisionDetector() != null : "CollisionDetector should be initialized";
        assert game.getScoreBoard() != null : "ScoreBoard should be initialized";
        
        // Start the game
        game.startGame();
        
        // Verify game state after start
        assert game.isGameOver() == false : "Game should not be over immediately after start";
    }

    /**
     * Tests the core collision detection rule with a simple scenario.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector detector = game.getCollisionDetector();
        
        // Create a bird at a position that should collide with ground
        Bird bird = new Bird(100, 560); // Bird below ground level
        
        // Create a list of pipes (empty for this test)
        java.util.List<Pipe> pipes = new java.util.ArrayList<>();
        
        // Test collision with ground
        boolean collision = detector.detectCollision(bird, pipes);
        assert collision == true : "Bird should collide with ground";
        
        // Create a bird at a position that should not collide
        Bird birdNoCollision = new Bird(100, 300); // Bird in middle of screen
        
        // Test no collision
        collision = detector.detectCollision(birdNoCollision, pipes);
        assert collision == false : "Bird should not collide with anything in empty game";
    }

    /**
     * Main method to run the tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("testGameInitializationAndStart: PASSED");
        } catch (AssertionError e) {
            System.out.println("testGameInitializationAndStart: FAILED");
            e.printStackTrace();
        }
        
        try {
            test.testCollisionDetectionRule();
            System.out.println("testCollisionDetectionRule: PASSED");
        } catch (AssertionError e) {
            System.out.println("testCollisionDetectionRule: FAILED");
            e.printStackTrace();
        }
        
        System.out.println("All tests completed.");
    }
}