import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank should start with 50 health", 50, game.getPlayer().getHealth());
        assertEquals("Player tank should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at y=100", 100, game.getPlayer().getY());
        
        // Verify initial state of enemy tanks
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start with 50 health", 50, game.getEnemies()[i].getHealth());
        }
        
        // Verify initial state of bullets array
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertEquals("Bullets array should have size 100", 100, game.getBullets().length);
        
        // Verify map boundaries
        assertNotNull("Map boundaries should not be null", game.getMap().getBoundaries());
        assertTrue("Map should have valid boundaries", 
            game.getMap().getBoundaries().getWidth() > 0 && 
            game.getMap().getBoundaries().getHeight() > 0);
    }
    
    /**
     * Tests one small core rule: tank movement and firing functionality.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a new game instance
        Game game = new Game();
        
        // Store initial positions
        int initialPlayerX = game.getPlayer().getX();
        int initialPlayerY = game.getPlayer().getY();
        
        // Run one iteration of the game
        game.run();
        
        // Verify player moved
        assertTrue("Player should have moved right", game.getPlayer().getX() > initialPlayerX);
        assertEquals("Player y position should remain unchanged", initialPlayerY, game.getPlayer().getY());
        
        // Verify that a bullet was fired and added to the bullets array
        boolean bulletFired = false;
        for (Bullet bullet : game.getBullets()) {
            if (bullet != null) {
                bulletFired = true;
                // Verify bullet was fired from correct position
                assertEquals("Bullet should be fired from player x position", 
                    game.getPlayer().getX(), bullet.getX());
                assertEquals("Bullet should be fired from player y position", 
                    game.getPlayer().getY(), bullet.getY());
                break;
            }
        }
        assertTrue("A bullet should have been fired", bulletFired);
    }
}