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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank should start with 50 health", 50, game.getPlayer().getHealth());
        
        // Verify initial state of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start with 30 health", 30, game.getEnemies()[i].getHealth());
        }
        
        // Verify initial state of bullets array
        assertEquals("Should have 50 bullets", 50, game.getBullets().length);
        
        // Verify map boundaries
        assertNotNull("Map boundaries should not be null", game.getMap().getBoundaries());
        assertEquals("Map width should be 800", 800, game.getMap().getBoundaries().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getBoundaries().getHeight());
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at a known position that should collide with the bullet
        Tank tank = new Tank(100, 100, 50);
        
        // Manually add the bullet to the game's bullets array
        game.getBullets()[0] = bullet;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game.getPlayer(), game.getEnemies(), game.getBullets(), game.getMap());
        
        // Verify that the bullet was removed from the array due to collision
        assertNull("Bullet should be removed after collision", game.getBullets()[0]);
        
        // Verify that the tank's health was reduced
        assertEquals("Tank health should be reduced by 10", 40, tank.getHealth());
    }
}