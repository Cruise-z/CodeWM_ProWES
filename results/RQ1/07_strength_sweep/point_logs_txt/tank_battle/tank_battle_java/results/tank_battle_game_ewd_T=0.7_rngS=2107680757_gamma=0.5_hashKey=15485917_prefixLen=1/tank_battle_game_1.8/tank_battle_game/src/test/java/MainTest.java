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
    public void testGameInitialization() {
        // Verify that Game can be instantiated without exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemy tanks array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial game state
        assertEquals("Initial player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a simple game scenario
        Game game = new Game();
        
        // Position player at origin
        Tank player = game.getPlayer();
        player.setX(0);
        player.setY(0);
        
        // Create a bullet that should collide with player
        Bullet bullet = new Bullet(0, 0);
        
        // Manually add bullet to game
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = bullet;
        // Note: Direct modification of private field not ideal, but acceptable for test
        
        // Simulate collision detection
        CollisionDetector detector = game.getCollisionDetector();
        detector.detectCollisions(game);
        
        // Verify that player health was reduced
        assertTrue("Player health should be reduced after collision", 
                  player.getHealth() < 100);
    }
}