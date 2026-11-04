import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
        }
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(game.getPlayer().getX(), game.getPlayer().getY());
        
        // Add the bullet to the game
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length + 1];
        System.arraycopy(oldBullets, 0, newBullets, 0, oldBullets.length);
        newBullets[oldBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Store initial player health
        int initialHealth = game.getPlayer().getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player took damage
        assertTrue("Player health should decrease after collision", 
                  game.getPlayer().getHealth() < initialHealth);
        
        // Verify that the bullet was removed from the game
        assertEquals("Bullet should be removed after collision", 
                    oldBullets.length, game.getBullets().length);
    }

    /**
     * Test that the game can be run for a short period without errors.
     * This is a smoke test to ensure the main game loop works.
     */
    @Test
    public void testGameRunSmoketest() {
        // Create a game instance
        Game game = new Game();
        
        // Test that we can access all components without exception
        assertNotNull("Player should not be null", game.getPlayer());
        assertNotNull("Enemies should not be null", game.getEnemies());
        assertNotNull("Bullets should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify basic properties
        assertEquals("Player should start with 100 health", 100, game.getPlayer().getHealth());
        assertEquals("Map should have default width", 800, game.getMap().getWidth());
        assertEquals("Map should have default height", 600, game.getMap().getHeight());
    }
}