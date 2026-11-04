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
    public void testGameInitialization() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has the expected number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the expected maximum bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates that the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that should collide with the player tank
        // Player tank is at position (100, 100), bullet at (105, 105)
        Bullet bullet = new Bullet(105, 105, 10);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health decreased
        assertEquals("Player health should decrease by bullet damage", 
                    initialHealth - bullet.getDamage(), player.getHealth());
    }
}