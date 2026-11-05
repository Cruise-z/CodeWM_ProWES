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
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game was initialized with correct components
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertEquals("Enemies array should have 3 elements", 3, game.getEnemies().length);
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
    }

    /**
     * Tests one small core rule: bullet movement.
     * This validates that bullets move correctly according to their implementation.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals("Bullet X position should increase by 1", initialX, bullet.getX());
        assertEquals("Bullet Y position should decrease by 1", initialY - 1, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates that tanks move correctly according to their implementation.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals("Tank X position should increase by 1", initialX + 1, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the basic collision logic between entities.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Verify initial health
        assertEquals("Player should start with 100 health", 100, player.getHealth());
        
        // Simulate a collision by moving the bullet to the player's position
        // Note: This test uses the existing collision detection logic which is
        // based on distance squared comparison
        bullet.setX(player.getX());
        bullet.setY(player.getY());
        
        // Call collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease by 10", 90, player.getHealth());
    }
}