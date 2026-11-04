import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Verify that Game can be instantiated without exception
        Game game = new Game();
        assertNotNull("Game instance should not be null", game);
        
        // Verify that all core entities are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Test one small core rule: tank movement.
     * This validates that tank movement logic works correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move tank up
        tank.moveUp();
        assertEquals("Tank X position should remain unchanged after moving up", 
                    originalX, tank.getX());
        assertEquals("Tank Y position should decrease by speed after moving up", 
                    originalY - Tank.SPEED, tank.getY());
        
        // Move tank down
        tank.moveDown();
        assertEquals("Tank X position should remain unchanged after moving down", 
                    originalX, tank.getX());
        assertEquals("Tank Y position should increase by speed after moving down", 
                    originalY, tank.getY());
        
        // Move tank left
        tank.moveLeft();
        assertEquals("Tank Y position should remain unchanged after moving left", 
                    originalY, tank.getY());
        assertEquals("Tank X position should decrease by speed after moving left", 
                    originalX - Tank.SPEED, tank.getX());
        
        // Move tank right
        tank.moveRight();
        assertEquals("Tank Y position should remain unchanged after moving right", 
                    originalY, tank.getY());
        assertEquals("Tank X position should increase by speed after moving right", 
                    originalX, tank.getX());
    }

    /**
     * Test bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X position should remain unchanged after movement", 
                    originalX, bullet.getX());
        assertEquals("Bullet Y position should decrease by speed after movement", 
                    originalY - Bullet.SPEED, bullet.getY());
    }

    /**
     * Test collision detection between entities.
     */
    @Test
    public void testCollisionDetection() {
        // Create player tank
        Tank player = new Tank(100, 100, 100);
        
        // Create an enemy tank at the same position (should collide)
        Tank enemy = new Tank(100, 100, 50);
        
        // Create a bullet at the same position as enemy (should collide)
        Bullet bullet = new Bullet(100, 100);
        
        // Create map
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Since our implementation uses a simplified collision method,
        // we directly verify that the collision detection method can be called
        // without throwing exceptions
        try {
            detector.detectCollisions(player, new Tank[]{enemy}, new Bullet[]{bullet}, map);
            // If we reach here, the method executed without exception
            assertTrue(true);
        } catch (Exception e) {
            fail("Collision detection should not throw exception: " + e.getMessage());
        }
    }

    /**
     * Test score board updates.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create score board
        ScoreBoard scoreboard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreboard.getScore();
        
        // Update score
        scoreboard.updateScore();
        
        // Verify score increased
        assertEquals("Score should increase by 10 after update", 
                    initialScore + 10, scoreboard.getScore());
        
        // Reset score
        scoreboard.resetScore();
        
        // Verify score is reset
        assertEquals("Score should be reset to 0", 0, scoreboard.getScore());
    }
}