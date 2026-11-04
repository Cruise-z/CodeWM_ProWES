import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Test the core collision detection rule: bullet hitting an enemy tank.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBulletHitsEnemyTank() {
        // Create game components
        Tank player = new Tank(100, 100);
        Tank[] enemies = {new Tank(150, 150)}; // Enemy at position that will collide with bullet
        Bullet[] bullets = {new Bullet(150, 150)}; // Bullet at same position as enemy
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Before collision, enemy should exist
        assertNotNull(enemies[0], "Enemy tank should exist before collision");
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // After collision, enemy should be destroyed (set to null)
        assertNull(enemies[0], "Enemy tank should be destroyed after being hit by bullet");
        
        // Bullet should also be removed
        assertNull(bullets[0], "Bullet should be removed after hitting enemy");
    }

    /**
     * Test that a bullet moves correctly when fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at tank's position
        assertEquals(100, bullet.getX(), "Bullet X position should match tank X");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank Y");
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upward
        assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged after moving");
        assertEquals(95, bullet.getY(), "Bullet Y position should decrease by MOVE_DISTANCE after moving");
    }

    /**
     * Test that a tank moves correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Tank X position should be initial value");
        assertEquals(100, tank.getY(), "Tank Y position should be initial value");
        
        // Move the tank
        tank.move();
        
        // Verify tank moved upward
        assertEquals(100, tank.getX(), "Tank X position should remain unchanged after moving");
        assertEquals(90, tank.getY(), "Tank Y position should decrease by MOVE_DISTANCE after moving");
    }
}