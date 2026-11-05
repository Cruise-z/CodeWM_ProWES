import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Arrange - Nothing needed for this test
        Game game = null;
        
        // Act
        try {
            game = new Game();
            game.run();
        } catch (Exception e) {
            fail("Game initialization or run failed with exception: " + e.getMessage());
        }
        
        // Assert
        assertNotNull("Game should be initialized", game);
    }

    /**
     * Test core rule: collision detection between bullet and tank.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Arrange
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(120, 120); // Positioned to collide with tank
        Map map = new Map();
        CollisionDetector detector = new CollisionDetector();
        
        // Act
        // We need to manually trigger collision detection to verify the logic
        // Since the actual collision handling is not exposed through public APIs,
        // we directly test the collision checking method
        
        // Check if our bullet and tank are colliding (should be true based on positioning)
        boolean isColliding = detector.isColliding(bullet, player);
        
        // Assert
        assertTrue("Bullet should collide with tank", isColliding);
        
        // Additional verification: ensure the tank's health decreases after collision
        int initialHealth = player.getHealth();
        detector.checkBulletTankCollision(new Bullet[]{bullet}, player, new Tank[0]);
        assertEquals("Tank health should decrease by 10", initialHealth - 10, player.getHealth());
    }
}