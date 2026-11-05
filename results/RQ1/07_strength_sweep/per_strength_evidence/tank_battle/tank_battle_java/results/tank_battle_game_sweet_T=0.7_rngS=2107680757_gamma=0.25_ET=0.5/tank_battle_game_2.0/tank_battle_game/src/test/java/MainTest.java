import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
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
        
        // Verify that the game has the correct number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the correct max bullet count
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests core collision detection rule: bullet-tank collision.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create test game components
        Tank player = new Tank(100, 100, 100);
        Tank[] enemies = {new Tank(200, 200, 50)};
        Bullet[] bullets = {new Bullet(120, 120)}; // Bullet at collision position
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Before collision, player health should be 100
        assertEquals("Player health should be 100 before collision", 100, player.getHealth());
        
        // Before collision, enemy health should be 50
        assertEquals("Enemy health should be 50 before collision", 50, enemies[0].getHealth());
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // After collision, player health should be reduced
        assertEquals("Player health should be 90 after collision", 90, player.getHealth());
        
        // After collision, enemy health should be reduced
        assertEquals("Enemy health should be 40 after collision", 40, enemies[0].getHealth());
    }
}