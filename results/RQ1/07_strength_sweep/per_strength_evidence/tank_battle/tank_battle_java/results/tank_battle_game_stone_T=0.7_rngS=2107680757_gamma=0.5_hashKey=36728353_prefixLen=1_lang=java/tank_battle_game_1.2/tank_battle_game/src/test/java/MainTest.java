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
     * Tests core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet X position should be 100", 100, bullet.getX());
        assertEquals("Bullet Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assertEquals("Bullet X position should be 105 after moving", 105, bullet.getX());
        assertEquals("Bullet Y position should remain 100", 100, bullet.getY());
    }

    /**
     * Tests core rule: tank movement.
     * Verifies that tanks move correctly in different directions.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank X position should be 50", 50, tank.getX());
        assertEquals("Tank Y position should be 50", 50, tank.getY());
        
        // Move tank up
        tank.move("up");
        assertEquals("Tank X position should remain 50", 50, tank.getX());
        assertEquals("Tank Y position should be 40", 40, tank.getY());
        
        // Move tank right
        tank.move("right");
        assertEquals("Tank X position should be 60", 60, tank.getX());
        assertEquals("Tank Y position should remain 40", 40, tank.getY());
        
        // Move tank down
        tank.move("down");
        assertEquals("Tank X position should remain 60", 60, tank.getX());
        assertEquals("Tank Y position should be 50", 50, tank.getY());
        
        // Move tank left
        tank.move("left");
        assertEquals("Tank X position should be 50", 50, tank.getX());
        assertEquals("Tank Y position should remain 50", 50, tank.getY());
    }

    /**
     * Tests core rule: collision detection.
     * Verifies that collisions are detected between bullets and tanks.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        assertNotNull("Player tank should not be null", player);
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        assertNotNull("Bullet should be fired", bullet);
        
        // Move the bullet to collide with the player tank
        // Position the bullet near the player tank (which starts at 100,100)
        bullet = new Bullet(95, 95); // Close enough to collide
        
        // Manually add bullet to game for testing
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player tank health decreased
        assertTrue("Player tank should have less health after collision",
                player.getHealth() < 100);
    }

    /**
     * Tests core rule: map boundaries.
     * Verifies that map boundaries are correctly checked.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map instance
        Map map = new Map();
        
        // Test positions within boundaries
        assertTrue("Position (100, 100) should be within boundaries",
                map.isWithinBoundaries(100, 100));
        assertTrue("Position (0, 0) should be within boundaries",
                map.isWithinBoundaries(0, 0));
        assertTrue("Position (799, 599) should be within boundaries",
                map.isWithinBoundaries(799, 599));
        
        // Test positions outside boundaries
        assertFalse("Position (-1, 100) should be outside boundaries",
                map.isWithinBoundaries(-1, 100));
        assertFalse("Position (100, -1) should be outside boundaries",
                map.isWithinBoundaries(100, -1));
        assertFalse("Position (800, 100) should be outside boundaries",
                map.isWithinBoundaries(800, 100));
        assertFalse("Position (100, 600) should be outside boundaries",
                map.isWithinBoundaries(100, 600));
    }
}