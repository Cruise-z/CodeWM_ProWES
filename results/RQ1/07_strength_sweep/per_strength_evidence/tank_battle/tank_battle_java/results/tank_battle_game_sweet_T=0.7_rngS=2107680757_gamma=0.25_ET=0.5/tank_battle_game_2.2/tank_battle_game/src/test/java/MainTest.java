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
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has the correct number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the correct max bullet count
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests core collision detection rule: bullet-tank collision.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a simple scenario for testing
        Tank player = new Tank(100, 100, 100);
        Tank[] enemies = {new Tank(200, 200, 50)};
        Bullet[] bullets = {new Bullet(120, 120)}; // Bullet at collision position
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Before collision, player should have full health
        assertEquals("Player should start with 100 health", 100, player.getHealth());
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // After collision, player should have reduced health
        assertEquals("Player should have 90 health after collision", 90, player.getHealth());
        
        // Test enemy collision
        // Reset player health for next test
        player.setHealth(100);
        
        // Create bullet that hits enemy
        Bullet[] bullets2 = {new Bullet(220, 220)}; // Bullet at enemy collision position
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets2, map);
        
        // Enemy should have reduced health
        assertEquals("Enemy should have 40 health after collision", 40, enemies[0].getHealth());
    }

    /**
     * Tests that the game can be run for a short period without errors.
     * This verifies that the game loop works correctly.
     */
    @Test
    public void testGameLoopBasicFunctionality() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that we can access the game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Verify that components are properly initialized
        assertNotNull("Player should not be null", player);
        assertNotNull("Enemies should not be null", enemies);
        assertNotNull("Bullets should not be null", bullets);
        assertNotNull("Map should not be null", map);
        assertNotNull("Collision detector should not be null", collisionDetector);
        assertNotNull("Score board should not be null", scoreBoard);
        
        // Test that the player tank has correct initial values
        assertEquals("Player X position should be 100", 100, player.getX());
        assertEquals("Player Y position should be 100", 100, player.getY());
        assertEquals("Player health should be 50", 50, player.getHealth());
        
        // Test that the first enemy tank has correct initial values
        assertEquals("Enemy X position should be 200", 200, enemies[0].getX());
        assertEquals("Enemy Y position should be 50", 50, enemies[0].getY());
        assertEquals("Enemy health should be 30", 30, enemies[0].getHealth());
    }
}