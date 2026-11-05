/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
        
        // Verify initial state
        assertEquals(3, game.getEnemies().length, "Should have 3 enemy tanks");
        assertArrayEquals(new Bullet[0], game.getBullets(), "Bullets array should be empty initially");
    }

    /**
     * Tests the core rule of collision detection between player and enemy tanks.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player and first enemy tank
        Tank player = game.getPlayer();
        Tank enemy = game.getEnemies()[0];
        
        // Store initial health values
        int initialPlayerHealth = player.getHealth();
        int initialEnemyHealth = enemy.getHealth();
        
        // Manually set tanks to same position to force collision
        player.setX(100);
        player.setY(100);
        enemy.setX(100);
        enemy.setY(100);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify health has been reduced
        assertEquals(initialPlayerHealth - 10, player.getHealth(), 
                     "Player health should decrease by 10 on collision");
        assertEquals(initialEnemyHealth - 10, enemy.getHealth(), 
                     "Enemy health should decrease by 10 on collision");
    }
}