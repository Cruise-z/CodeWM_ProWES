import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.player);
        assertNotNull("Enemies array should not be null", game.enemies);
        assertNotNull("Map should not be null", game.map);
        assertNotNull("Collision detector should not be null", game.collisionDetector);
        assertNotNull("Score board should not be null", game.scoreBoard);
        
        // Run the game for one iteration
        game.run();
        
        // Verify that the game ran without throwing an exception
        assertTrue("Game should run successfully", true);
    }

    /**
     * Tests core collision detection rule.
     * Verifies that when a bullet hits a tank, the tank's health decreases.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.player;
        
        // Store original health
        int originalHealth = player.getHealth();
        
        // Create a bullet that will collide with the player
        Bullet bullet = new Bullet(player.getX() + player.getWidth() - 5, 
                                  player.getY() + player.getHeight() / 2);
        
        // Add the bullet to the game
        Bullet[] newBullets = new Bullet[game.bullets.length + 1];
        System.arraycopy(game.bullets, 0, newBullets, 0, game.bullets.length);
        newBullets[game.bullets.length] = bullet;
        game.bullets = newBullets;
        
        // Run collision detection
        game.collisionDetector.detectCollisions(player, game.enemies, game.bullets, game.map);
        
        // Verify that the player's health decreased
        assertTrue("Player health should decrease after collision", 
                  player.getHealth() < originalHealth);
    }
}