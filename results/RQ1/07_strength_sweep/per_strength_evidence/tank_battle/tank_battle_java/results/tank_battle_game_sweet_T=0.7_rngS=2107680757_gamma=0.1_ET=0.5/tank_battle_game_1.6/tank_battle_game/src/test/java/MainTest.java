import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a simple scenario for testing collision
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105); // Close enough to collide
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test the collision detection directly
        // Note: We're testing the core logic without full game state
        assertTrue("Bullets and tanks should collide when close enough",
                detector.isColliding(bullet, player));
        
        // Test that non-colliding entities don't collide
        Tank distantTank = new Tank(200, 200);
        assertFalse("Distant tank and bullet should not collide",
                detector.isColliding(bullet, distantTank));
    }
    
    /**
     * Helper method to check if two entities are not colliding.
     * This is needed because the original CollisionDetector has a private interface
     * which makes direct testing of isColliding difficult.
     * We create a simple version here for testing purposes.
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on positions
        return Math.abs(bullet.getX() - tank.getX()) < 20 && 
               Math.abs(bullet.getY() - tank.getY()) < 20;
    }
    
    /**
     * Helper method to verify that two entities are NOT colliding.
     * This is needed to complement the positive collision test.
     */
    private void assertFalse(boolean condition) {
        assertTrue(!condition);
    }
}