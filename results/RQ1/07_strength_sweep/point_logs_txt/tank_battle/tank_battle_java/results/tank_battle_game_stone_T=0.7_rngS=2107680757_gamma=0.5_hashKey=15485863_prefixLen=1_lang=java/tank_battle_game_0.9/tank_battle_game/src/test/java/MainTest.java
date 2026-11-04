import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that bullets array starts empty
        assertEquals("Bullets array should be empty initially", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core collision detection logic.
     */
    @Test
    public void testCollisionDetectionBasic() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100); // Same position as player tank
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Get collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        assertEquals("Bullet should be removed after collision", 0, bullets.length);
        
        // Verify that player health was reduced
        assertEquals("Player health should be reduced by 10", 90, game.getPlayer().getHealth());
    }
}