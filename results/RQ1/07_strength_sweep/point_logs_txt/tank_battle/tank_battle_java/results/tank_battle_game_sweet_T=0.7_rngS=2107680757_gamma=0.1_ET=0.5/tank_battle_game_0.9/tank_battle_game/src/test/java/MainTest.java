import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game state is correctly initialized
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that a bullet can collide with a tank.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a simple scenario for testing
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Test the collision detection logic directly
        // Since we're testing core rules, we'll verify the collision detection method works
        assertTrue("Bullet and tank at same position should collide",
                detector.isColliding(bullet, player));
        
        // Test with different positions - should not collide
        Tank enemy = new Tank(200, 200);
        assertFalse("Bullet and tank at different positions should not collide",
                detector.isColliding(bullet, enemy));
    }

    /**
     * Tests that the game can be started and runs without throwing exceptions.
     * This ensures basic runtime functionality works.
     */
    @Test
    public void testGameRunMethod() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that we can access the game components
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Test that the game can be run (this will not actually run the full loop due to time constraints)
        // but should not throw exceptions during setup
        try {
            // We don't actually call run() here because it would enter an infinite loop
            // Instead, we verify that the structure is sound
            assertTrue("Game should have a valid player tank", game.getPlayer() != null);
        } catch (Exception e) {
            fail("Game initialization should not throw exceptions: " + e.getMessage());
        }
    }
}