import static org.junit.Assert.*;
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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial scores
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection functionality works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.getBullets()[0] = bullet;
        
        // Verify initial health
        assertEquals("Player tank should start with 100 health", 100, game.getPlayer().getHealth());
        
        // Simulate collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced
        assertEquals("Player tank health should be reduced by 10 after collision", 90, game.getPlayer().getHealth());
        
        // Verify that the bullet was removed
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
    }
}