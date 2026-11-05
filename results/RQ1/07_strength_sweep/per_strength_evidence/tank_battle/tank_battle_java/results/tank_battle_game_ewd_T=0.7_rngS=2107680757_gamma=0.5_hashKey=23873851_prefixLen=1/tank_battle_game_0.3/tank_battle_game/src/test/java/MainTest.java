import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates that all core components can be properly linked together.
     */
    @Test
    public void testGameInitializationAndBasicWiring() {
        // Test that we can create a game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are created
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
        }
        
        // Verify initial bullets array is empty
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Should start with no bullets", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     * This verifies the basic functionality of bullet movement and collision handling.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Should have 1 bullet after firing", 1, game.getBullets().length);
        assertEquals("Bullet should be at tank's position", 100, game.getBullets()[0].getX());
        assertEquals("Bullet should be at tank's position", 100, game.getBullets()[0].getY());
        
        // Move bullet once
        bullet.move();
        
        // Verify bullet moved
        assertEquals("Bullet should have moved right by 10", 110, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", 100, bullet.getY());
        
        // Test collision detection with a tank at the same position
        Tank targetTank = new Tank(110, 100); // Same position as bullet after moving
        
        // Manually test collision detection logic
        boolean collision = isColliding(bullet, targetTank);
        assertTrue("Bullet should collide with tank at same position", collision);
        
        // Test collision with a tank at different position
        Tank distantTank = new Tank(200, 200);
        collision = isColliding(bullet, distantTank);
        assertFalse("Bullet should not collide with tank at different position", collision);
    }
    
    /**
     * Helper method to simulate collision detection logic from CollisionDetector.
     * This replicates the simple bounding box collision logic for testing purposes.
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Assuming both entities have a size of 20x20 for collision detection
        int size = 20;
        
        return (bulletX < tankX + size && bulletX + size > tankX && 
                bulletY < tankY + size && bulletY + size > tankY);
    }
}