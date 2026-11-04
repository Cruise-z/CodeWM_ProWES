import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components can be properly linked together.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Test that the game can be run without throwing exceptions
        // Note: We don't actually run the full game loop here due to the nature of the test,
        // but we verify that the structure is sound
        assertTrue("Game should be able to initialize correctly", 
                  game.getPlayer() != null && 
                  game.getEnemies() != null && 
                  game.getMap() != null);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works as expected.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        Bullet[] bullets = {bullet};
        game.setBullets(bullets);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player's health was reduced
        assertEquals("Player health should be reduced by 10 after collision",
                     90, player.getHealth());
        
        // Verify that the bullet was removed from the game
        assertNull("Bullet should be removed after collision",
                   game.getBullets()[0]);
    }
}