import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game, "Game should be initialized");
        
        // Run the game once
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exception");
    }

    /**
     * Test core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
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
        
        // Verify bullet moved up (negative y direction)
        assertEquals(initialX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(initialY - Bullet.SPEED, bullet.getY(), "Bullet Y position should decrease by speed");
    }

    /**
     * Test core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved diagonally (positive x and y direction)
        assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by 10");
        assertEquals(initialY + 10, tank.getY(), "Tank Y position should increase by 10");
    }

    /**
     * Test core rule: collision detection between bullet and tank.
     * Verifies simple distance-based collision logic.
     */
    @Test
    public void testBulletTankCollision() {
        // Create a player tank at position (100, 100)
        Tank player = new Tank(100, 100);
        
        // Create an enemy tank at position (115, 115) - within collision range
        Tank enemy = new Tank(115, 115);
        
        // Create a bullet at position (110, 110) - close enough to hit enemy
        Bullet bullet = new Bullet(110, 110);
        
        // Create a map
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, new Tank[]{enemy}, new Bullet[]{bullet}, map);
        
        // Verify that enemy took damage (health reduced by 10)
        assertEquals(90, enemy.getHealth(), "Enemy health should be reduced by 10");
    }

    /**
     * Test core rule: score updates.
     * Verifies that score is updated correctly.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased by 10
        assertEquals(initialScore + 10, scoreBoard.getScore(), "Score should increase by 10");
    }
}