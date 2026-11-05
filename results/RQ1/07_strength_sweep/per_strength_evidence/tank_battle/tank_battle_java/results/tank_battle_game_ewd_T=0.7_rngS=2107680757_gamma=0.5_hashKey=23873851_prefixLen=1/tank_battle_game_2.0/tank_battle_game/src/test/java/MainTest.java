import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        game = new Game();
    }

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated
     * and its core components are properly initialized.
     */
    @Test
    public void testGameInitialization() {
        assertNotNull("Game should not be null", game);
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
    }

    /**
     * Tests one small core rule: tank movement and firing functionality.
     * Verifies that a tank can move and fire a bullet correctly.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial position
        int initialX = player.getX();
        int initialY = player.getY();
        
        // Move the tank
        player.move();
        
        // Verify tank moved
        assertNotEquals("Tank X position should change after moving", initialX, player.getX());
        assertNotEquals("Tank Y position should change after moving", initialY, player.getY());
        
        // Fire a bullet
        Bullet bullet = player.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Verify bullet starts at tank's position
        assertEquals("Bullet X position should match tank's X position", player.getX(), bullet.getX());
        assertEquals("Bullet Y position should match tank's Y position", player.getY(), bullet.getY());
    }

    /**
     * Tests the basic game loop execution without errors.
     * This ensures the main game flow works correctly.
     */
    @Test
    public void testGameRun() {
        // Simply run the game once to ensure no exceptions occur
        game.run();
        
        // Verify game components still exist
        assertNotNull("Player tank should still exist after running", game.getPlayer());
        assertNotNull("Enemies array should still exist after running", game.getEnemies());
        assertNotNull("Bullets array should still exist after running", game.getBullets());
    }
}