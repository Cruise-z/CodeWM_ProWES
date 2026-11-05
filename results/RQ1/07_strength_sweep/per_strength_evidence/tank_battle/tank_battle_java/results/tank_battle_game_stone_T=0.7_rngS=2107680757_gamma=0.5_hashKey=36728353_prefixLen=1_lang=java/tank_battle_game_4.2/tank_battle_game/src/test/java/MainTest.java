import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize the game instance
        this.game = new Game();
    }

    /**
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the game initializes with correct number of enemies.
     */
    @Test
    public void testGameInitialization() {
        // Check that player tank exists
        assertNotNull("Player tank should be initialized", game.getPlayer());

        // Check that enemies array is initialized
        assertNotNull("Enemies array should be initialized", game.getEnemies());

        // Check that there are exactly 2 enemies
        assertEquals("There should be exactly 2 enemies", 2, game.getEnemies().length);

        // Check that bullets array is initialized
        assertNotNull("Bullets array should be initialized", game.getBullets());

        // Check that map is initialized
        assertNotNull("Map should be initialized", game.getMap());

        // Check that collision detector is initialized
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());

        // Check that score board is initialized
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests that the player tank can move.
     */
    @Test
    public void testPlayerMovement() {
        // Get initial position
        int initialX = game.getPlayer().getX();
        int initialY = game.getPlayer().getY();

        // Move the player
        game.getPlayer().move();

        // Check that position changed
        assertNotEquals("Player X position should change after moving", initialX, game.getPlayer().getX());
        assertNotEquals("Player Y position should change after moving", initialY, game.getPlayer().getY());
    }

    /**
     * Tests that the player can fire a bullet.
     */
    @Test
    public void testPlayerFiring() {
        // Fire a bullet
        Bullet bullet = game.getPlayer().fire();

        // Check that bullet was created
        assertNotNull("Bullet should be created when firing", bullet);

        // Check that bullet has correct initial position
        assertEquals("Bullet X position should be at tank's right edge", 
                     game.getPlayer().getX() + game.getPlayer().getWidth(), 
                     bullet.getX());
        assertEquals("Bullet Y position should be at tank's center", 
                     game.getPlayer().getY() + game.getPlayer().getHeight() / 2, 
                     bullet.getY());
    }

    /**
     * Tests that the collision detector can detect collisions.
     */
    @Test
    public void testCollisionDetection() {
        // Create a tank and bullet that should collide
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(120, 120);

        // Check collision
        boolean collision = game.getCollisionDetector().isColliding(tank, bullet);

        assertTrue("Tank and bullet should be colliding", collision);
    }

    /**
     * Tests that the score board can update score.
     */
    @Test
    public void testScoreUpdate() {
        // Get initial score
        int initialScore = game.getScoreBoard().getScore();

        // Update score
        game.getScoreBoard().updateScore();

        // Check that score increased
        assertEquals("Score should increase by 10", initialScore + 10, game.getScoreBoard().getScore());
    }

    /**
     * Tests that the game run method executes without throwing exceptions.
     */
    @Test
    public void testGameRun() {
        // This test just ensures the run method doesn't throw an exception
        // The actual game logic is tested through other more specific tests
        try {
            game.run();
        } catch (Exception e) {
            fail("Game run method should not throw exceptions: " + e.getMessage());
        }
    }
}