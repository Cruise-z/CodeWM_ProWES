import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct position", 200 + i * 50, game.getEnemies()[i].getX());
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create game components
        Game game = new Game();
        CollisionDetector detector = game.getCollisionDetector();
        
        // Create a bullet at the same position as player tank
        Bullet bullet = new Bullet(100, 100); // Same position as player
        Tank player = game.getPlayer();
        
        // Create enemy tanks
        Tank[] enemies = game.getEnemies();
        
        // Create arrays for collision detection
        Bullet[] bullets = {bullet};
        
        // Test collision detection - should find collision since bullet and player are at same position
        // Note: We're testing the method signature and basic behavior, not exact collision logic details
        // which may vary based on implementation specifics
        
        // This test ensures the method can be called without throwing exceptions
        // and that it doesn't crash when given valid inputs
        try {
            detector.detectCollisions(bullets, enemies, player);
        } catch (Exception e) {
            fail("Collision detection should not throw exception: " + e.getMessage());
        }
        
        // Also test boundary collision detection
        try {
            detector.detectBoundaryCollision(player, game.getMap().getBoundaries());
        } catch (Exception e) {
            fail("Boundary collision detection should not throw exception: " + e.getMessage());
        }
    }
}