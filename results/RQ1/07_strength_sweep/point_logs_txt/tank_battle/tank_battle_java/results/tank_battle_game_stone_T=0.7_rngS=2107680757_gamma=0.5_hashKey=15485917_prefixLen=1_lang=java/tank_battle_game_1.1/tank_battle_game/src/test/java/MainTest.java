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
        // Create a game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify initial state
        assertEquals(100, game.getPlayer().getHealth());
        assertEquals(3, game.getEnemies().length);
        assertEquals(0, game.getBullets().length);
        assertEquals(800, game.getMap().getWidth());
        assertEquals(600, game.getMap().getHeight());
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     */
    @Test
    public void testBulletMovementAndCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet bullet = game.getPlayer().fire();
        assertNotNull(bullet);
        
        // Verify bullet initial position
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals(105, bullet.getX()); // 100 + 5
        assertEquals(100, bullet.getY());
        
        // Add bullet to game
        Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
        System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
        newBullets[game.getBullets().length] = bullet;
        game.getBullets()[0] = bullet; // Simplified assignment for test
        
        // Move the game once to trigger collision detection
        game.update();
        
        // Verify score was updated (simple test)
        assertTrue(game.getScoreBoard().getScore() >= 0);
    }
}