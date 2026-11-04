import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Test that bullets array starts empty
        assertArrayEquals("Bullets array should start empty", new Bullet[0], game.getBullets());
    }

    /**
     * Tests the core rule of bullet firing and movement.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletFiringAndMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet is created
        assertNotNull("Bullet should not be null after firing", bullet);
        
        // Verify bullet starts at player position
        assertEquals("Bullet X position should match player X", player.getX(), bullet.getX());
        assertEquals("Bullet Y position should match player Y", player.getY(), bullet.getY());
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X should have increased by 1", player.getX() + 1, bullet.getX());
        assertEquals("Bullet Y should remain the same", player.getY(), bullet.getY());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet is now in game
        Bullet[] bullets = game.getBullets();
        assertEquals("There should be 1 bullet in the game", 1, bullets.length);
        assertSame("Added bullet should be the same reference", bullet, bullets[0]);
    }

    /**
     * Tests tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial position
        int initialX = player.getX();
        int initialY = player.getY();
        
        // Move the tank
        player.move();
        
        // Verify tank moved correctly
        assertEquals("Tank X should have increased by 1", initialX + 1, player.getX());
        assertEquals("Tank Y should remain the same", initialY, player.getY());
    }

    /**
     * Tests map boundary functionality.
     */
    @Test
    public void testMapBoundaries() {
        // Create a game instance
        Game game = new Game();
        
        // Get the map
        Map map = game.getMap();
        
        // Get boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are set correctly
        assertEquals("Min X should be 0", 0, boundaries.getX());
        assertEquals("Min Y should be 0", 0, boundaries.getY());
        assertEquals("Max X should be 800", 800, boundaries.getX() + boundaries.getWidth());
        assertEquals("Max Y should be 600", 600, boundaries.getY() + boundaries.getHeight());
        
        // Test point containment
        assertTrue("Point inside boundaries should be contained", 
                  boundaries.contains(400, 300));
        assertFalse("Point outside boundaries should not be contained", 
                   boundaries.contains(-10, 300));
        assertFalse("Point outside boundaries should not be contained", 
                   boundaries.contains(810, 300));
        assertFalse("Point outside boundaries should not be contained", 
                   boundaries.contains(400, -10));
        assertFalse("Point outside boundaries should not be contained", 
                   boundaries.contains(400, 610));
    }
}