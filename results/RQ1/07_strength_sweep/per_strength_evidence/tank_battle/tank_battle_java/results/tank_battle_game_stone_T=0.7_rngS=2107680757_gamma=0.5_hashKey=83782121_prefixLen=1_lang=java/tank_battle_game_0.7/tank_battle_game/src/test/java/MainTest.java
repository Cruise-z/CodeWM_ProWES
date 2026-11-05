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
    public void testGameInstantiation() {
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Test that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when the move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify the tank moved correctly
        assertEquals("Tank should have moved horizontally", 
                    initialX + Tank.SPEED, tank.getX());
        assertEquals("Tank should remain at same vertical position", 
                    initialY, tank.getY());
    }

    /**
     * Tests bullet creation and movement.
     * Verifies that bullets are created at the correct position and move correctly.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at the correct position
        assertEquals("Bullet should be created at tank's center X",
                    tank.getX() + tank.getWidth() / 2, bullet.getX());
        assertEquals("Bullet should be created at tank's center Y",
                    tank.getY() + tank.getHeight() / 2, bullet.getY());
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify the bullet moved correctly (upward)
        assertEquals("Bullet should have moved vertically", 
                    initialY - Bullet.SPEED, bullet.getY());
        assertEquals("Bullet should remain at same horizontal position", 
                    initialX, bullet.getX());
    }

    /**
     * Tests map boundaries functionality.
     * Verifies that the map correctly reports its boundaries and checks points/rectangles.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        
        // Test getting map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertEquals("Map width should match expected value", 
                    Map.MAP_WIDTH, boundaries.width);
        assertEquals("Map height should match expected value", 
                    Map.MAP_HEIGHT, boundaries.height);
        
        // Test point within bounds
        assertTrue("Point within map should be considered within bounds", 
                  map.isWithinBounds(100, 100));
        
        // Test point outside bounds
        assertFalse("Point outside map should not be considered within bounds", 
                   map.isWithinBounds(-10, 100));
        
        // Test rectangle fully within bounds
        java.awt.Rectangle rect = new java.awt.Rectangle(100, 100, 50, 50);
        assertTrue("Rectangle fully within bounds should return true", 
                  map.isFullyWithinBounds(rect));
        
        // Test rectangle partially outside bounds
        java.awt.Rectangle rect2 = new java.awt.Rectangle(-10, 100, 50, 50);
        assertFalse("Rectangle partially outside bounds should return false", 
                   map.isFullyWithinBounds(rect2));
    }

    /**
     * Tests collision detection between bullet and tank.
     * Verifies that collision detection works for simple cases.
     */
    @Test
    public void testCollisionDetection() {
        // Create game with player tank and bullet
        Game game = new Game();
        Tank player = game.getPlayer();
        
        // Fire a bullet from player tank
        Bullet bullet = player.fire();
        
        // Move bullet to same position as player tank (collision scenario)
        bullet = new Bullet(player.getX() + player.getWidth() / 2, 
                           player.getY() + player.getHeight() / 2);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify health was reduced
        assertEquals("Player health should be reduced by 25", 
                    initialHealth - 25, player.getHealth());
    }
}