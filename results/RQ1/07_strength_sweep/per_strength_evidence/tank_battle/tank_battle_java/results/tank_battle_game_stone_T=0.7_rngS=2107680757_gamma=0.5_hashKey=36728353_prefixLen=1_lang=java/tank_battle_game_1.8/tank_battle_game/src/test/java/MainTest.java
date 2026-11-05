import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core bootstrap functionality.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getClass().getField("player").get(game));
        assertNotNull(game.getClass().getField("enemies").get(game));
        assertNotNull(game.getClass().getField("bullets").get(game));
        assertNotNull(game.getClass().getField("map").get(game));
        assertNotNull(game.getClass().getField("collisionDetector").get(game));
        assertNotNull(game.getClass().getField("scoreBoard").get(game));
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() throws Exception {
        // Create necessary components
        Map map = new Map();
        CollisionDetector detector = new CollisionDetector();
        
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Create a bullet that should collide with the tank
        Bullet bullet = new Bullet(100, 100, true);
        
        // Store original health
        int originalHealth = tank.getHealth();
        
        // Perform collision detection
        detector.detectCollisions(bullet, new Tank[]{tank}, map);
        
        // Verify that the tank took damage
        assertTrue(tank.getHealth() < originalHealth);
        
        // Verify that the tank is not destroyed yet (since damage was 25 and max health is 100)
        assertFalse(tank.isDestroyed());
        
        // Create another bullet that should destroy the tank
        Bullet bullet2 = new Bullet(100, 100, true);
        
        // Apply enough damage to destroy tank
        for (int i = 0; i < 4; i++) {
            detector.detectCollisions(bullet2, new Tank[]{tank}, map);
        }
        
        // Verify that the tank is now destroyed
        assertTrue(tank.isDestroyed());
    }
}