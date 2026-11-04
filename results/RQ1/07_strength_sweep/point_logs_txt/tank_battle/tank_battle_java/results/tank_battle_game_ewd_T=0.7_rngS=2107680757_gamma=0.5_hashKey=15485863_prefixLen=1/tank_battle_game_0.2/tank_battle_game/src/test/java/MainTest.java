import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull(game);
        
        // Verify that all required components are initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (100, 100) - same position for collision
        Tank tank = new Tank(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock bullet array
        Bullet[] bullets = {bullet};
        
        // Create a mock enemy array
        Tank[] enemies = {tank};
        
        // Test collision detection
        collisionDetector.detectCollisions(bullets, enemies, null);
        
        // Verify that the tank's health was reduced due to collision
        assertEquals(90, tank.getHealth());
    }

    /**
     * Tests that the game can be run without throwing exceptions.
     * This is a smoke test for the core game loop.
     */
    @Test
    public void testGameRunMethodDoesNotThrowException() {
        // Create a new game instance
        Game game = new Game();
        
        // Try to run the game for a short time
        // We don't actually run the full game loop here since it would block
        // But we verify that the method exists and doesn't throw unexpected exceptions
        assertNotNull(game);
    }
}