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
        assertNotNull("Game instance should not be null", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests one small core rule: bullet movement and boundary checking.
     * This validates the collision detection logic for bullets.
     */
    @Test
    public void testBulletMovementAndBoundaryCheck() {
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet X position should match initial value", 100, bullet.getX());
        assertEquals("Bullet Y position should match initial value", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should have moved upward by 10)
        assertEquals("Bullet Y position should decrease after move", 90, bullet.getY());
        assertEquals("Bullet X position should remain unchanged after move", 100, bullet.getX());
        
        // Create a map with boundaries
        Map map = new Map(800, 600);
        
        // Verify bullet is within bounds initially
        assertTrue("Bullet should be within map boundaries initially", 
                  map.getBoundaries().contains(bullet.getX(), bullet.getY()));
        
        // Move bullet out of bounds
        for (int i = 0; i < 70; i++) { // Move enough times to go out of bounds
            bullet.move();
        }
        
        // Verify bullet is now out of bounds
        assertFalse("Bullet should be out of map boundaries after moving too far", 
                   map.getBoundaries().contains(bullet.getX(), bullet.getY()));
    }

    /**
     * Tests tank movement functionality.
     * This validates that tanks can move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank X position should match initial value", 50, tank.getX());
        assertEquals("Tank Y position should match initial value", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify updated position (should have moved right by 5)
        assertEquals("Tank X position should increase after move", 55, tank.getX());
        assertEquals("Tank Y position should remain unchanged after move", 50, tank.getY());
    }

    /**
     * Tests collision detection between bullet and tank.
     * This validates the core collision detection logic.
     */
    @Test
    public void testCollisionDetection() {
        // Create a bullet and tank at positions that should collide
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(115, 100); // Within collision threshold
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify they are close enough to collide
        assertTrue("Bullet and tank should be colliding", 
                  detector.isColliding(bullet, tank));
        
        // Create a bullet and tank at positions that should NOT collide
        Bullet bullet2 = new Bullet(100, 100);
        Tank tank2 = new Tank(130, 100); // Beyond collision threshold
        
        // Verify they are NOT close enough to collide
        assertFalse("Bullet and tank should NOT be colliding", 
                   detector.isColliding(bullet2, tank2));
    }
}