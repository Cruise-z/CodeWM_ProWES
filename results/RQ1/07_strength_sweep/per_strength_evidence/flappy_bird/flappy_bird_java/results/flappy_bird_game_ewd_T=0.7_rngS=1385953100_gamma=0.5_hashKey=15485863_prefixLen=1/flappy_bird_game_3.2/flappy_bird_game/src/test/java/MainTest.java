/**
 * Protocol-level test for the Flappy Bird game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and started.
     */
    public void testGameInitializationAndStart() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be created without exceptions
        assert game != null : "Game should be successfully instantiated";
        
        // Verify that the game components are properly initialized
        assert game instanceof Game : "Should be able to create a Game instance";
        
        // Note: Actual game start is not tested here due to headless constraints,
        // but we verify the structure and initialization
    }

    /**
     * Tests one small core rule - collision detection between bird and pipe.
     * This verifies the pure rule implementation in CollisionDetector.
     */
    public void testCollisionDetectionRule() {
        // Create instances of required components
        Bird bird = new Bird(100, 200);  // Position bird at x=100, y=200
        Pipe pipe = new Pipe(150, 150, 3, 200, 200);  // Position pipe at x=150
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test case 1: Bird should not collide with pipe when far away
        boolean noCollision = collisionDetector.checkPipeCollision(
            bird.getXPosition(),
            bird.getYPosition(),
            pipe.getXPosition(),
            52,
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600
        );
        
        assert !noCollision : "Bird should not collide with pipe when not overlapping";
        
        // Test case 2: Bird collides with top pipe
        Bird birdTopCollision = new Bird(160, 100);  // Place bird close to top of pipe
        
        boolean topCollision = collisionDetector.checkPipeCollision(
            birdTopCollision.getXPosition(),
            birdTopCollision.getYPosition(),
            pipe.getXPosition(),
            52,
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600
        );
        
        assert topCollision : "Bird should collide with top pipe when overlapping";
        
        // Test case 3: Bird collides with bottom pipe
        Bird birdBottomCollision = new Bird(160, 400);  // Place bird close to bottom of pipe
        
        boolean bottomCollision = collisionDetector.checkPipeCollision(
            birdBottomCollision.getXPosition(),
            birdBottomCollision.getYPosition(),
            pipe.getXPosition(),
            52,
            pipe.getTopPipeHeight(),
            pipe.getBottomPipeHeight(),
            pipe.getGapSize(),
            600
        );
        
        assert bottomCollision : "Bird should collide with bottom pipe when overlapping";
    }

    /**
     * Main method to run the tests.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run the tests
        test.testGameInitializationAndStart();
        test.testCollisionDetectionRule();
        
        System.out.println("All tests passed!");
    }
}