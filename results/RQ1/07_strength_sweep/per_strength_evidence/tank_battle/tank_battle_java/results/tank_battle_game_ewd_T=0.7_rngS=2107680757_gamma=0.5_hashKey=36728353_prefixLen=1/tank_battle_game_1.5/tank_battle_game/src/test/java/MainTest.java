import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated", game);
        
        // Test that the game can be run (no exceptions thrown)
        game.run();
    }

    /**
     * Tests the core rule of collision detection between tank and bullet.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        assertNotNull("Player tank should exist", player);
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        assertNotNull("Bullet should be fired", bullet);
        
        // Move the bullet to collide with the player (same position)
        // Note: In real implementation, this would be more complex
        // For testing purposes, we directly manipulate coordinates
        bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player took damage (collision occurred)
        assertTrue("Player should have taken damage after collision",
                player.getHealth() < 100);
    }

    /**
     * Tests that the tank can move and fire bullets correctly.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Initial X position should be 100", 100, tank.getX());
        assertEquals("Initial Y position should be 100", 100, tank.getY());
        
        // Move the tank up
        tank.moveUp();
        assertEquals("After moving up, X should remain 100", 100, tank.getX());
        assertEquals("After moving up, Y should be 90", 90, tank.getY());
        
        // Move the tank left
        tank.moveLeft();
        assertEquals("After moving left, X should be 90", 90, tank.getX());
        assertEquals("After moving left, Y should remain 90", 90, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        assertNotNull("Bullet should be fired", bullet);
        assertEquals("Bullet X should match tank X", 90, bullet.getX());
        assertEquals("Bullet Y should match tank Y", 90, bullet.getY());
    }

    /**
     * Tests that the map boundaries are correctly defined.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        assertNotNull("Map should be instantiated", map);
        
        // Get boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertNotNull("Boundaries should exist", boundaries);
        
        // Check dimensions
        assertEquals("Map width should be 800", 800, boundaries.width);
        assertEquals("Map height should be 600", 600, boundaries.height);
        
        // Check if points are within boundaries
        assertTrue("Point (400, 300) should be within boundaries", 
                map.isWithinBoundaries(400, 300));
        assertFalse("Point (-10, 300) should be outside boundaries", 
                map.isWithinBoundaries(-10, 300));
        assertFalse("Point (810, 300) should be outside boundaries", 
                map.isWithinBoundaries(810, 300));
        assertFalse("Point (400, -10) should be outside boundaries", 
                map.isWithinBoundaries(400, -10));
        assertFalse("Point (400, 610) should be outside boundaries", 
                map.isWithinBoundaries(400, 610));
    }
}