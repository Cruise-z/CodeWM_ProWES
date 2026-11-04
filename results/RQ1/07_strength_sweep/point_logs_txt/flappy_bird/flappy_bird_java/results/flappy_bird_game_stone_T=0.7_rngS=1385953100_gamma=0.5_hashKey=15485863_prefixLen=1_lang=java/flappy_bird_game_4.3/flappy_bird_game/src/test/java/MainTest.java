/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the main game can be instantiated and started without errors.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getBird() != null : "Bird should be initialized";
        assert game.getScoreBoard() != null : "ScoreBoard should be initialized";
        assert game.getPipes() != null : "Pipes array should be initialized";
        
        // Test that we can call flap method without errors
        game.flap();
        
        // Test that we can get score without errors
        int initialScore = game.getScore();
        assert initialScore == 0 : "Initial score should be 0";
    }
    
    /**
     * Tests one small core rule: collision detection with a simple scenario.
     * Verifies that collision is detected correctly when bird hits a pipe.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bird at a known position
        Bird bird = game.getBird();
        bird.setYPosition(100.0); // Place bird at y=100
        
        // Create a pipe at a known position that would collide with the bird
        Pipe pipe = new Pipe(100.0); // Pipe at x=100
        pipe.generate(); // Generate pipe heights
        pipe.setTopHeight(150); // Top pipe ends at y=150
        pipe.setBottomY(300); // Bottom pipe starts at y=300
        
        // Add the pipe to the game
        game.setPipes(new Pipe[]{pipe});
        
        // Create a collision detector
        CollisionDetector cd = new CollisionDetector();
        
        // Test collision - bird at y=100, top pipe ends at y=150, so no collision expected
        boolean collision1 = cd.detectCollision(bird, game.getPipes());
        assert !collision1 : "No collision expected when bird is above top pipe";
        
        // Move bird down to y=200, now it's between top and bottom pipes
        bird.setYPosition(200.0);
        boolean collision2 = cd.detectCollision(bird, game.getPipes());
        assert collision2 : "Collision expected when bird is between pipes";
        
        // Move bird below the bottom pipe
        bird.setYPosition(400.0);
        boolean collision3 = cd.detectCollision(bird, game.getPipes());
        assert collision3 : "Collision expected when bird is below bottom pipe";
    }
    
    /**
     * Runs all tests in this class.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndStart();
            System.out.println("testGameInitializationAndStart: PASSED");
        } catch (AssertionError e) {
            System.out.println("testGameInitializationAndStart: FAILED - " + e.getMessage());
        }
        
        try {
            test.testSimpleCollisionDetection();
            System.out.println("testSimpleCollisionDetection: PASSED");
        } catch (AssertionError e) {
            System.out.println("testSimpleCollisionDetection: FAILED - " + e.getMessage());
        }
        
        System.out.println("All tests completed.");
    }
}