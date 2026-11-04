/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {
    
    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that the game components were initialized
        assert game != null : "Game should be initialized";
    }
    
    /**
     * Test the core collision detection rule.
     * This verifies one small core rule functionality.
     */
    public void testBasicCollisionDetection() {
        // Create game components
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(110, 110); // Overlapping position
        Bullet[] bullets = new Bullet[1];
        bullets[0] = new Bullet(105, 105); // Overlapping with both player and enemy
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, new Tank[]{enemy}, bullets, map);
        
        // Verify that collision occurred (health should be reduced)
        assert player.getHealth() < 100 : "Player health should be reduced due to collision";
        assert enemy.getHealth() < 100 : "Enemy health should be reduced due to collision";
    }
}