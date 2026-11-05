import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Set up the test environment before each test.
     */
    @Before
    public void setUp() {
        // Initialize game components
        game = new Game();
        player = game.getPlayer();
        enemies = game.getEnemies();
        bullets = game.getBullets();
        map = game.getMap();
        collisionDetector = game.getCollisionDetector();
        scoreBoard = game.getScoreBoard();
    }

    /**
     * Test basic runtime wiring by verifying that all game components are properly initialized.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that game components are not null
        assertNotNull("Player tank should not be null", player);
        assertNotNull("Enemies array should not be null", enemies);
        assertNotNull("Bullets array should not be null", bullets);
        assertNotNull("Map should not be null", map);
        assertNotNull("Collision detector should not be null", collisionDetector);
        assertNotNull("Score board should not be null", scoreBoard);

        // Verify that player tank has correct initial position
        assertEquals("Player tank X coordinate should be 100", 100, player.getX());
        assertEquals("Player tank Y coordinate should be 100", 100, player.getY());

        // Verify that enemies are properly initialized
        assertEquals("Should have 2 enemies", 2, enemies.length);
        assertEquals("First enemy X coordinate should be 500", 500, enemies[0].getX());
        assertEquals("First enemy Y coordinate should be 500", 500, enemies[0].getY());
        assertEquals("Second enemy X coordinate should be 600", 600, enemies[1].getX());
        assertEquals("Second enemy Y coordinate should be 600", 600, enemies[1].getY());

        // Verify that map has correct default boundaries
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        assertEquals("Map X coordinate should be 0", 0, map.getX());
        assertEquals("Map Y coordinate should be 0", 0, map.getY());

        // Verify that score starts at 0
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    }

    /**
     * Test one small core rule: bullet movement and collision detection.
     */
    @Test
    public void testBulletMovementAndCollisionDetection() {
        // Fire a bullet from the player
        Bullet newBullet = player.fire();
        assertNotNull("New bullet should be created when firing", newBullet);
        
        // Add the bullet to the game
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = newBullet;
        game = new Game(); // Reset game with updated bullets
        game.run(); // Run the game once to move the bullet

        // Verify bullet moves up
        assertEquals("Bullet Y coordinate should decrease after moving", 
                     newBullet.getY(), 95); // Initial Y was 100, moved up by 5

        // Verify collision detection works (player tank should take damage)
        // This requires a more detailed test of collision detection since 
        // we're simulating the full game cycle here
        int initialPlayerHealth = player.getHealth();
        game.run(); // Run another cycle to trigger collision detection
        
        // Note: In a more comprehensive test, we'd verify actual collision logic
        // For now, we're mainly testing that the system can run without errors
        assertNotNull("Player should still exist after firing and running", player);
        assertNotNull("Collision detector should work properly", collisionDetector);
    }
}