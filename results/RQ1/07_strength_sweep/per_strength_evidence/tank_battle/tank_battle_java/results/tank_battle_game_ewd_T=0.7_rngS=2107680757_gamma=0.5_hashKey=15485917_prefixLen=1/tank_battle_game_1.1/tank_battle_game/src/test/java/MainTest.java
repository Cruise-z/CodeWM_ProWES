import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that bullets array is empty initially
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Bullets array should be empty initially", 0, game.getBullets().length);
    }

    /**
     * Tests the core rule: tank firing creates a bullet.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testTankFiringCreatesBullet() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet
        Bullet bullet = player.fire();
        
        // Verify that a bullet was created
        assertNotNull("Bullet should not be null after firing", bullet);
        
        // Verify bullet position matches tank position
        assertEquals("Bullet X should match tank X", player.getX(), bullet.getX());
        assertEquals("Bullet Y should match tank Y", player.getY(), bullet.getY());
        
        // Verify bullet was added to game
        Bullet[] bullets = game.getBullets();
        assertEquals("There should be 1 bullet in the game", 1, bullets.length);
        assertSame("The bullet should be the same reference", bullet, bullets[0]);
    }
}