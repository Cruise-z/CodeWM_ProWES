import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Test the core rule: bullet movement.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet X position should be 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should move upward by SPEED=10)
        assertEquals("Bullet X position should remain 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 90 after moving up", 90, bullet.getY());
    }

    /**
     * Test the core rule: tank movement.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank X position should be 50", 50, tank.getX());
        assertEquals("Tank Y position should be 50", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify updated position (should move right by SPEED=5)
        assertEquals("Tank X position should be 55 after moving right", 55, tank.getX());
        assertEquals("Tank Y position should remain 50", 50, tank.getY());
    }

    /**
     * Test the core rule: collision detection between bullet and tank.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (100, 100) - same position for collision
        Tank tank = new Tank(100, 100);
        
        // Set tank health
        tank.setHealth(100);
        
        // Add bullet to game
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Manually set the player tank
        game.getClass().getDeclaredMethod("setPlayer", Tank.class).invoke(game, tank);
        
        // Check collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify tank health decreased due to collision
        assertEquals("Tank health should decrease by 10", 90, tank.getHealth());
    }
}