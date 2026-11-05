import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game can run without throwing exceptions
        // This tests the basic orchestration flow
        game.run();
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for testing
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.move(); // Move once to change position
        
        // Create a bullet at the same position as the player
        Bullet testBullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(testBullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player took damage (health decreased)
        assertTrue("Player should have taken damage from collision", 
                  player.getHealth() < 100); // Assuming starting health was 100
    }
}