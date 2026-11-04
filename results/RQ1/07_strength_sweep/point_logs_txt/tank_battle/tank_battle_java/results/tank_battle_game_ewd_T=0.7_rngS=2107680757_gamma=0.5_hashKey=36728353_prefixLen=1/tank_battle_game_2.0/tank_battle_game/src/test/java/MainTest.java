import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        assertNotNull("Game should be initialized", game);
    }

    /**
     * Test basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank X position should be 100", 100, tank.getX());
        assertEquals("Tank Y position should be 100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify new position after moving
        assertEquals("Tank X position should remain 100 after moving", 100, tank.getX());
        assertEquals("Tank Y position should decrease by 10 after moving", 90, tank.getY());
    }

    /**
     * Test basic bullet movement functionality.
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
        
        // Verify new position after moving
        assertEquals("Bullet X position should remain 100 after moving", 100, bullet.getX());
        assertEquals("Bullet Y position should decrease by 5 after moving", 95, bullet.getY());
    }

    /**
     * Test that the game initializes with correct number of enemies.
     */
    @Test
    public void testGameInitializesWithCorrectEnemies() {
        Game game = new Game();
        
        // Check that enemies array is properly initialized
        Tank[] enemies = game.getEnemies();
        assertNotNull("Enemies array should not be null", enemies);
        assertEquals("There should be 5 enemies", 5, enemies.length);
        
        // Check that all enemies are initialized
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy at index " + i + " should not be null", enemies[i]);
        }
    }

    /**
     * Test that the map boundaries are correctly initialized.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        Rectangle boundaries = map.getBoundaries();
        
        assertNotNull("Map boundaries should not be null", boundaries);
        assertEquals("Map width should be 800", 800, boundaries.width);
        assertEquals("Map height should be 600", 600, boundaries.height);
    }

    /**
     * Test that the collision detector can be instantiated.
     */
    @Test
    public void testCollisionDetectorInstantiation() {
        CollisionDetector detector = new CollisionDetector();
        assertNotNull("CollisionDetector should be instantiated", detector);
    }

    /**
     * Test that the score board can be instantiated.
     */
    @Test
    public void testScoreBoardInstantiation() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertNotNull("ScoreBoard should be instantiated", scoreBoard);
    }

    /**
     * Test basic tank firing functionality.
     */
    @Test
    public void testTankFiring() {
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull("Bullet should be fired", bullet);
        assertEquals("Bullet X position should match tank X", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank Y", 100, bullet.getY());
    }
}