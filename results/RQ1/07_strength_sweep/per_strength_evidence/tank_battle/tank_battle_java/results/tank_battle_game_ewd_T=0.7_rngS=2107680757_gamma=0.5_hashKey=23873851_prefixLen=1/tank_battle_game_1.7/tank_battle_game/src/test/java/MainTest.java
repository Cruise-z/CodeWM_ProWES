import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank should start with 100 health", 100, game.getPlayer().getHealth());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify initial state of enemies
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial state of bullets array
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertEquals("Bullets array should be empty initially", 0, game.getBullets().length);
    }

    /**
     * Test one small core rule: bullet movement after firing.
     */
    @Test
    public void testBulletMovementAfterFiring() {
        // Create a new game instance
        Game game = new Game();
        
        // Fire a bullet from the player
        Bullet playerBullet = game.getPlayer().fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", playerBullet);
        
        // Store initial position
        int initialX = playerBullet.getX();
        int initialY = playerBullet.getY();
        int initialDirection = playerBullet.getDirection();
        
        // Move the bullet
        playerBullet.move();
        
        // Verify bullet moved correctly based on direction
        // Player tank starts facing right (0 degrees), so X should increase
        assertEquals("Bullet should move in correct direction (right)", initialX + 10, playerBullet.getX());
        assertEquals("Bullet Y position should remain unchanged when moving right", initialY, playerBullet.getY());
        assertEquals("Bullet direction should remain unchanged", initialDirection, playerBullet.getDirection());
    }

    /**
     * Test collision detection between bullet and tank.
     */
    @Test
    public void testCollisionDetection() {
        // Create a new game instance
        Game game = new Game();
        
        // Move player tank to a known position
        game.getPlayer().setX(100);
        game.getPlayer().setY(100);
        
        // Fire a bullet from player
        Bullet bullet = game.getPlayer().fire();
        
        // Add bullet to game bullets array
        Bullet[] newBullets = new Bullet[game.getBullets().length + 1];
        System.arraycopy(game.getBullets(), 0, newBullets, 0, game.getBullets().length);
        newBullets[game.getBullets().length] = bullet;
        game.getBullets()[0] = bullet; // Simplified assignment for test
        
        // Move bullet to same position as player tank (collision)
        bullet.setX(100);
        bullet.setY(100);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify player health decreased
        assertEquals("Player health should decrease after collision", 90, game.getPlayer().getHealth());
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new game instance
        Game game = new Game();
        
        // Get initial score
        int initialScore = game.getScoreBoard().getScore();
        
        // Update score
        game.getScoreBoard().updateScore();
        
        // Verify score increased
        assertEquals("Score should increase after update", initialScore + 10, game.getScoreBoard().getScore());
    }
}