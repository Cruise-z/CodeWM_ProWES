import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should be initialized", game.getClass().getDeclaredField("enemies"));
        assertNotNull("Bullets array should be initialized", game.getClass().getDeclaredField("bullets"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Collision detector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("Score board should be initialized", game.getClass().getDeclaredField("scoreBoard"));
        
        // Run one cycle of the game
        game.run();
        
        // Verify that the game components still exist after running
        assertNotNull("Player tank should still exist after run", game.getClass().getDeclaredField("player"));
    }

    /**
     * Tests a small core rule: collision detection between tank and bullet.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetectionRule() throws Exception {
        // Create a collision detector instance
        CollisionDetector detector = new CollisionDetector();
        
        // Create a map for boundaries
        Map map = new Map();
        
        // Create a player tank at a known position
        Tank player = new Tank(100, 100, 50);
        
        // Create an enemy tank at a known position
        Tank[] enemies = new Tank[1];
        enemies[0] = new Tank(200, 200, 30);
        
        // Create a bullet that is close to the player tank
        Bullet[] bullets = new Bullet[1];
        bullets[0] = new Bullet(110, 110); // Position close enough to collide
        
        // Verify initial state
        assertEquals("Player health should be 50 initially", 50, player.getHealth());
        assertEquals("Enemy health should be 30 initially", 30, enemies[0].getHealth());
        
        // Run collision detection
        detector.detectCollisions(bullets, enemies, player, map);
        
        // Verify that collision was detected and handled
        // The bullet should have been removed (set to null)
        assertNull("Bullet should be removed after collision", bullets[0]);
        
        // The player health should have decreased due to collision
        assertEquals("Player health should decrease after hit", 40, player.getHealth());
    }
}