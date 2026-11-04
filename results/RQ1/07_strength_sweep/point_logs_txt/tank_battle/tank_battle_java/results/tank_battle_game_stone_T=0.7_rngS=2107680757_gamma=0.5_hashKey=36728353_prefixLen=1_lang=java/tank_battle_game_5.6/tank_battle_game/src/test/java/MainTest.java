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
     * Set up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize the game instance
        this.game = new Game();
    }

    /**
     * Test that the game can be instantiated without exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Test that the game initializes with correct components.
     */
    @Test
    public void testGameInitialization() {
        // Verify that the game has initialized its components
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Test the basic runtime wiring by running the game once.
     */
    @Test
    public void testGameRun() {
        // This test verifies that the game can be run without throwing exceptions
        // The actual game logic is tested through individual component tests
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Test core rule: Tank movement.
     * Verify that a tank's position changes after moving.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        tank.move();
        
        // After moving, position should have changed
        assertTrue("Tank X position should change after move", tank.getX() > initialX);
        assertTrue("Tank Y position should change after move", tank.getY() > initialY);
    }

    /**
     * Test core rule: Bullet movement.
     * Verify that a bullet's position changes after moving.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        int initialY = bullet.getY();
        
        bullet.move();
        
        // After moving upward, Y position should decrease
        assertTrue("Bullet Y position should decrease after move", bullet.getY() < initialY);
    }

    /**
     * Test core rule: Collision detection between tanks.
     * Verify that the collision detection logic can identify tank-tank collisions.
     */
    @Test
    public void testTankCollisionDetection() {
        // Create two tanks that are close enough to collide
        Tank tank1 = new Tank(100, 100);
        Tank tank2 = new Tank(120, 120); // Close to tank1
        
        // We're not actually testing the collision handling here,
        // just verifying that the collision detector can be called
        CollisionDetector detector = new CollisionDetector();
        assertDoesNotThrow(() -> detector.detectCollisions(tank1, new Tank[]{tank2}, new Bullet[0], new Map()),
                "Collision detection should not throw exceptions with valid inputs");
    }

    /**
     * Test core rule: Score updates.
     * Verify that the score board can update the score.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        int initialScore = scoreBoard.getScore();
        
        scoreBoard.updateScore();
        
        // After updating score, it should be higher
        assertTrue("Score should increase after update", scoreBoard.getScore() > initialScore);
    }

    /**
     * Helper method to check that a runnable does not throw an exception.
     * 
     * @param runnable the code to execute
     * @param message error message if exception occurs
     */
    private void assertDoesNotThrow(Runnable runnable, String message) {
        try {
            runnable.run();
        } catch (Exception e) {
            fail(message + ": " + e.getMessage());
        }
    }
}