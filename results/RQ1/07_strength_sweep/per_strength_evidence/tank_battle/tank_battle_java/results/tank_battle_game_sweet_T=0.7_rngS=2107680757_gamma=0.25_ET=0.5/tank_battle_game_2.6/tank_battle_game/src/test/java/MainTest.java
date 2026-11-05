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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has the correct number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the correct number of bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }
    
    /**
     * Tests a small core rule: collision detection between player and enemy tanks.
     * This verifies one specific collision rule implementation.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player and enemy tanks
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        
        // Verify initial state
        assertNotNull("Player should not be null", player);
        assertNotNull("Enemies array should not be null", enemies);
        
        // Test collision detection when tanks are at the same position
        // Move player to a specific position
        player.setX(100);
        player.setY(100);
        
        // Move first enemy to same position
        enemies[0].setX(100);
        enemies[0].setY(100);
        
        // Manually trigger collision detection
        game.getCollisionDetector().detectCollisions(player, enemies, game.getBullets(), game.getMap());
        
        // Both tanks should have reduced health due to collision
        assertTrue("Player health should be reduced after collision", player.getHealth() < 50);
        assertTrue("Enemy health should be reduced after collision", enemies[0].getHealth() < 30);
    }
    
    /**
     * Tests bullet movement and deactivation when going off-screen.
     */
    @Test
    public void testBulletMovementAndDeactivation() {
        // Create a bullet at the top of the screen
        Bullet bullet = new Bullet(400, 0);
        
        // Verify bullet is initially active
        assertTrue("Bullet should be active initially", bullet.isActive());
        
        // Move bullet upwards
        bullet.move();
        
        // Bullet should still be active
        assertTrue("Bullet should remain active after one move", bullet.isActive());
        
        // Move bullet many times to go off-screen
        for (int i = 0; i < 100; i++) {
            bullet.move();
        }
        
        // Bullet should be deactivated after going off-screen
        assertFalse("Bullet should be deactivated after going off-screen", bullet.isActive());
    }
    
    /**
     * Tests map boundaries are correctly defined.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map instance
        Map map = new Map();
        
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, boundaries.getWidth());
        assertEquals("Map height should be 600", 600, boundaries.getHeight());
        assertEquals("Map x should be 0", 0, boundaries.getX());
        assertEquals("Map y should be 0", 0, boundaries.getY());
    }
}