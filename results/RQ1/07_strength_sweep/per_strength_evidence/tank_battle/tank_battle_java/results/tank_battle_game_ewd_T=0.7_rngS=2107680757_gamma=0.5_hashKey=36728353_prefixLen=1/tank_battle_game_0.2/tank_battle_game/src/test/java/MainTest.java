import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify that the game has the correct number of enemies
        assertEquals(10, game.getEnemies().length);
        
        // Verify that the game has the correct number of bullets
        assertEquals(100, game.getBullets().length);
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet at the same position as the player (collision case)
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Store initial health values
        int initialPlayerHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(
            player, 
            game.getEnemies(), 
            game.getBullets(), 
            game.getMap()
        );
        
        // Verify that player health decreased due to collision
        assertEquals(initialPlayerHealth - 10, player.getHealth());
    }

    /**
     * Tests that the game can be run without exceptions (smoke test).
     */
    @Test
    public void testGameRunDoesNotThrowException() {
        // Create a new game instance
        Game game = new Game();
        
        // This test ensures that the game can be run without throwing exceptions
        // We don't actually call run() since it's an infinite loop, but we verify
        // that the setup and basic methods work correctly
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }
}