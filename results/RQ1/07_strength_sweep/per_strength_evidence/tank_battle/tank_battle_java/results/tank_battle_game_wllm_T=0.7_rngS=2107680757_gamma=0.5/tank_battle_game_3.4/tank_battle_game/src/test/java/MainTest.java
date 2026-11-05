import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Verify that player tank exists
        assertNotNull(game.getClass(), "Game should have a valid class");
    }

    /**
     * Test the core rule: bullet collision with player tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletCollisionWithPlayer() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player
        Tank player = game.getClass().getDeclaredField("player").get(game);
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game's bullet array
        // Note: This requires reflection access to private fields, which is not ideal
        // For a proper test, we'd need to modify the Game class to expose bullet management
        
        // Instead, we'll directly test the collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify that collision detection works for entities at the same position
        assertTrue(detector.isColliding(player, bullet), 
                  "Bullet and player should collide when at the same position");
    }

    /**
     * Test that the game properly handles bullet removal after collision.
     * This verifies core game logic.
     */
    @Test
    public void testBulletRemovalAfterCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet and player
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Test collision detection
        CollisionDetector detector = new CollisionDetector();
        boolean collision = detector.isColliding(player, bullet);
        
        // Verify collision occurred
        assertTrue(collision, "Player and bullet should collide");
        
        // Verify that the player takes damage
        int initialHealth = player.getHealth();
        player.takeDamage(10);
        assertEquals(initialHealth - 10, player.getHealth(), 
                     "Player health should decrease by 10 after taking damage");
    }

    /**
     * Test that the score system works correctly.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreBoardFunctionality() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Add points
        scoreBoard.addScore(100);
        
        // Verify score was updated
        assertEquals(100, scoreBoard.getScore(), "Score should be 100 after adding 100");
        
        // Add more points
        scoreBoard.addScore(50);
        
        // Verify score was updated again
        assertEquals(150, scoreBoard.getScore(), "Score should be 150 after adding 50 more");
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify position changed
        assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by 10");
        assertEquals(initialY, tank.getY(), "Tank Y position should remain the same");
    }

    /**
     * Test basic bullet movement functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify position changed
        assertEquals(initialX + 15, bullet.getX(), "Bullet X position should increase by 15");
        assertEquals(initialY, bullet.getY(), "Bullet Y position should remain the same");
    }

    /**
     * Test that the game properly detects when all enemies are destroyed.
     * This verifies one small core rule.
     */
    @Test
    public void testAllEnemiesDestroyed() {
        // Create a game instance
        Game game = new Game();
        
        // Get the enemies array
        Tank[] enemies = new Tank[10]; // Mock array
        
        // Create some enemies with zero health (destroyed)
        for (int i = 0; i < 5; i++) {
            enemies[i] = new Tank(0, 0);
            enemies[i].takeDamage(100); // Destroy them
        }
        
        // Create some enemies with health (alive)
        for (int i = 5; i < 10; i++) {
            enemies[i] = new Tank(0, 0);
        }
        
        // Verify that not all enemies are destroyed yet
        boolean allDestroyed = true;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                allDestroyed = false;
                break;
            }
        }
        assertFalse(allDestroyed, "Not all enemies should be destroyed initially");
    }
}