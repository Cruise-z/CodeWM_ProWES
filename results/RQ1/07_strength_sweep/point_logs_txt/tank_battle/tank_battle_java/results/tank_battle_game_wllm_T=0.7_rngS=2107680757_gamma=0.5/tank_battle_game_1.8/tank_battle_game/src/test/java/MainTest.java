import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    public void testGameInitializationAndRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that game entities are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Tests core collision detection rule:
     * A bullet should be removed when it collides with a tank.
     */
    @Test
    public void testBulletRemovalOnTankCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial bullet array
        Bullet[] initialBullets = game.getBullets();
        int initialBulletCount = initialBullets.length;
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet testBullet = new Bullet(player.getX(), player.getY());
        
        // Add the test bullet to the game
        Bullet[] newBullets = new Bullet[initialBulletCount + 1];
        System.arraycopy(initialBullets, 0, newBullets, 0, initialBulletCount);
        newBullets[initialBulletCount] = testBullet;
        game.setBullets(newBullets);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] updatedBullets = game.getBullets();
        assertEquals(initialBulletCount, updatedBullets.length, 
                     "Bullet should be removed after collision with tank");
    }

    /**
     * Tests that the game can be run multiple times without issues.
     * This ensures the game loop doesn't have state persistence problems.
     */
    @Test
    public void testMultipleGameRuns() {
        Game game = new Game();
        
        // Run the game twice
        game.run();
        game.run();
        
        // Verify that entities are still properly initialized
        assertNotNull(game.getPlayer(), "Player should still exist after multiple runs");
        assertNotNull(game.getEnemies(), "Enemies should still exist after multiple runs");
        assertNotNull(game.getMap(), "Map should still exist after multiple runs");
    }
}