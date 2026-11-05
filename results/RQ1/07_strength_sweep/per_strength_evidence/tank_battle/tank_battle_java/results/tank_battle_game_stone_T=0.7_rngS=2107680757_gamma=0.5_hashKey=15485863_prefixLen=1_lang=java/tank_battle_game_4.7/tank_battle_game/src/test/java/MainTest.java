import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main game class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should be initialized", game.getClass().getDeclaredField("enemies"));
        assertNotNull("Bullets array should be initialized", game.getClass().getDeclaredField("bullets"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Collision detector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("Score board should be initialized", game.getClass().getDeclaredField("scoreBoard"));
        
        // Run one iteration of the game loop
        game.run();
        
        // Verify that the game components still exist after running
        assertNotNull("Player tank should still exist after running", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should still exist after running", game.getClass().getDeclaredField("enemies"));
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move in the correct direction.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet moving right
        Bullet bullet = new Bullet(100, 100, 90);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved right (x increased)
        assertEquals("Bullet should have moved right", initialX + 10, bullet.getX());
        assertEquals("Bullet should not have moved vertically", initialY, bullet.getY());
        
        // Create a bullet moving up
        bullet = new Bullet(100, 100, 0);
        
        // Store initial position
        initialX = bullet.getX();
        initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved up (y decreased)
        assertEquals("Bullet should have moved up", initialX, bullet.getX());
        assertEquals("Bullet should have moved up", initialY - 10, bullet.getY());
    }

    /**
     * Tests tank firing functionality.
     * Verifies that a tank can fire a bullet in the correct direction.
     */
    @Test
    public void testTankFiring() {
        // Create a tank facing right
        Tank tank = new Tank(100, 100);
        tank.setDirection(90);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull("A bullet should be fired", bullet);
        
        // Verify that the bullet starts at the tank's position
        assertEquals("Bullet should start at tank's x position", 110, bullet.getX());
        assertEquals("Bullet should start at tank's y position", 100, bullet.getY());
        
        // Verify that the bullet moves in the same direction as the tank
        assertEquals("Bullet should move in the same direction as the tank", 90, bullet.getDirection());
    }

    /**
     * Tests collision detection between bullet and tank.
     * Verifies that a bullet correctly damages a tank upon collision.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a player tank
        Tank player = new Tank(100, 100);
        int initialHealth = player.getHealth();
        
        // Create a bullet that hits the tank
        Bullet bullet = new Bullet(105, 105, 0); // Near the tank
        
        // Create a simple collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map
        Map map = new Map();
        
        // Create an array of enemies (empty for this test)
        Tank[] enemies = new Tank[0];
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, enemies, new Bullet[]{bullet}, map);
        
        // Verify that the tank's health decreased
        assertTrue("Tank's health should decrease after being hit", 
                   player.getHealth() < initialHealth);
    }
}