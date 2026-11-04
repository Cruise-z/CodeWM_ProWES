import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This test validates that the core components can be properly initialized
     * and that the main game loop executes without throwing exceptions.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Run the game once to ensure basic functionality works
        game.run();
        
        // Verify that the score has been updated (should be non-negative after first run)
        assertTrue("Score should be non-negative after game run", game.getScoreBoard().getScore() >= 0);
    }

    /**
     * Test one small core rule: bullet movement.
     * This test verifies that bullets move correctly when fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify that bullet was created
        assertNotNull("Bullet should be created when tank fires", bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved correctly (should move upward by MOVE_DISTANCE)
        assertEquals("Bullet X position should remain unchanged", initialX, bullet.getX());
        assertEquals("Bullet Y position should decrease by MOVE_DISTANCE", 
                    initialY - Bullet.MOVE_DISTANCE, bullet.getY());
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This test verifies that the collision detection system can identify
     * when a bullet hits a tank.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a tank and a bullet at positions that should collide
        Tank tank = new Tank(50, 50);
        Bullet bullet = new Bullet(55, 55);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create arrays to hold the entities
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = null;
        Map map = new Map();
        
        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);
        
        // Get collisions
        List<CollisionDetector.Collision> collisions = collisionDetector.getCollisions();
        
        // Verify that a collision was detected
        assertNotNull("Collisions list should not be null", collisions);
        assertTrue("Should have at least one collision", collisions.size() > 0);
        
        // Verify that the collision type is correct
        CollisionDetector.Collision collision = collisions.get(0);
        assertEquals("First collision should be bullet-enemy", 
                    CollisionDetector.CollisionType.BULLET_ENEMY, collision.getType());
    }
}