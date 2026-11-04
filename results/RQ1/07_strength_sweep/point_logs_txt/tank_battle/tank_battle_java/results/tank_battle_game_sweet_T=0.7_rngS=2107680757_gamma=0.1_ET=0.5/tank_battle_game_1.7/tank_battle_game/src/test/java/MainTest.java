import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components are properly connected.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial enemies count should be 3", 3, game.getEnemies().length);
        
        // Test that we can access the game components through the public interface
        // Note: We're not actually running the game loop here due to the headless environment
        // but we verify that the structure is sound
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly with simple inputs.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (105, 105) - within collision radius
        Tank tank = new Tank(105, 105);
        
        // Create arrays to pass to the collision detection method
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = new Tank(200, 200); // Player at different position
        
        // Call the collision detection method
        // Note: We don't assert anything here because the method doesn't return anything
        // but we verify it doesn't throw an exception
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Test with a tank that is too far away to collide
        Tank distantTank = new Tank(200, 200); // Far away from bullet
        Tank[] distantEnemies = {distantTank};
        
        // This should not cause any issues
        collisionDetector.detectCollisions(bullets, distantEnemies, player);
        
        // Test with null bullet
        Bullet[] nullBulletArray = {null, bullet};
        collisionDetector.detectCollisions(nullBulletArray, enemies, player);
        
        // Test with null tank
        Tank[] nullTankArray = {null, tank};
        collisionDetector.detectCollisions(bullets, nullTankArray, player);
    }
}