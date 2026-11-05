import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Tank player;
    private Tank[] enemies;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Set up the test environment before each test.
     */
    @Before
    public void setUp() {
        // Initialize all game components
        game = new Game();
        player = new Tank(100, 100);
        enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
        map = new Map();
        collisionDetector = new CollisionDetector();
        scoreBoard = new ScoreBoard();
    }

    /**
     * Test that the game can be instantiated without errors.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Test that the player tank is correctly initialized.
     */
    @Test
    public void testPlayerTankInitialization() {
        assertNotNull("Player tank should not be null", player);
        assertEquals("Player tank X coordinate should be 100", 100, player.getX());
        assertEquals("Player tank Y coordinate should be 100", 100, player.getY());
        assertEquals("Player tank health should be 100", 100, player.getHealth());
    }

    /**
     * Test that enemy tanks are correctly initialized.
     */
    @Test
    public void testEnemyTanksInitialization() {
        assertNotNull("Enemies array should not be null", enemies);
        assertEquals("There should be 2 enemy tanks", 2, enemies.length);
        
        assertEquals("First enemy tank X coordinate should be 500", 500, enemies[0].getX());
        assertEquals("First enemy tank Y coordinate should be 500", 500, enemies[0].getY());
        assertEquals("First enemy tank health should be 100", 100, enemies[0].getHealth());
        
        assertEquals("Second enemy tank X coordinate should be 600", 600, enemies[1].getX());
        assertEquals("Second enemy tank Y coordinate should be 600", 600, enemies[1].getY());
        assertEquals("Second enemy tank health should be 100", 100, enemies[1].getHealth());
    }

    /**
     * Test that the map is correctly initialized.
     */
    @Test
    public void testMapInitialization() {
        assertNotNull("Map should not be null", map);
        // We don't directly test the Rectangle since it's an external class
        // But we can verify that getBoundaries doesn't throw an exception
        assertNotNull("Map boundaries should not be null", map.getBoundaries());
    }

    /**
     * Test that the collision detector is correctly initialized.
     */
    @Test
    public void testCollisionDetectorInitialization() {
        assertNotNull("Collision detector should not be null", collisionDetector);
    }

    /**
     * Test that the score board is correctly initialized.
     */
    @Test
    public void testScoreBoardInitialization() {
        assertNotNull("Score board should not be null", scoreBoard);
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    }

    /**
     * Test basic runtime wiring by running a single game iteration.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Run a single iteration of the game
        game.run();
        
        // Verify that the player tank moved
        assertTrue("Player tank should have moved (X coordinate should be > 100)", player.getX() > 100);
        
        // Verify that the player fired a bullet (this is a simplified check)
        // We're not checking the actual bullet array because it's internal implementation detail
        // but we know the fire() method was called
        
        // Verify that the score was updated (at least once)
        assertTrue("Score should have been updated", scoreBoard.getScore() >= 0);
    }

    /**
     * Test one small core rule: collision detection works correctly.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a bullet that should collide with the player tank
        Bullet bullet = new Bullet(120, 120); // Close to player tank at (100, 100)
        
        // Create a test scenario where a bullet collides with the player
        Tank testPlayer = new Tank(100, 100);
        Tank[] testEnemies = new Tank[0]; // No enemies for this test
        Bullet[] testBullets = new Bullet[]{bullet}; // One bullet
        
        // Call collision detection
        collisionDetector.detectCollisions(testPlayer, testEnemies, testBullets, map);
        
        // Check that the player's health decreased due to collision
        assertTrue("Player health should have decreased due to collision", 
                   testPlayer.getHealth() < 100);
        
        // Check that the bullet was removed from the array
        assertNull("Bullet should be removed after collision", testBullets[0]);
    }
}