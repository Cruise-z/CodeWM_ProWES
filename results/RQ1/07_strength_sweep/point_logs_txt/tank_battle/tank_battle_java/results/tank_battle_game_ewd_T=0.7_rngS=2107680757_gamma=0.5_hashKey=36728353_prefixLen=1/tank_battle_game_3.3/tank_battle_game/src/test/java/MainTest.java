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
        // But we can verify that the method returns something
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
    public void testGameRunIteration() {
        // Run one iteration of the game
        game.run();
        
        // Verify that the game components were accessed
        // This is a minimal test - in a real scenario we'd want to verify
        // more detailed behavior, but for the protocol test we just ensure
        // that the system doesn't crash during a single iteration
        assertNotNull("Game should still be accessible after run()", game);
    }

    /**
     * Test one small core rule: bullet firing from tank.
     */
    @Test
    public void testTankFiring() {
        // Have the player tank fire
        Bullet bullet = player.fire();
        
        // Verify that a bullet was created
        assertNotNull("Bullet should be fired from tank", bullet);
        
        // Verify bullet properties
        assertEquals("Bullet X position should match tank center", 
                     player.getX() + Tank.getWidth() / 2, bullet.getX());
        assertEquals("Bullet Y position should match tank center", 
                     player.getY() + Tank.getHeight() / 2, bullet.getY());
    }

    /**
     * Test one small core rule: bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(400, 300);
        
        // Record initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved upward (decreased Y)
        assertEquals("Bullet should have moved upward", 
                     initialY - Bullet.SPEED, bullet.getY());
    }

    /**
     * Test one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a player tank
        Tank player = new Tank(100, 100);
        
        // Create an enemy tank
        Tank enemy = new Tank(120, 120);
        
        // Create a bullet that should hit the enemy tank
        Bullet bullet = new Bullet(120, 120);
        
        // Create empty arrays for the test
        Tank[] enemies = {enemy};
        Bullet[] bullets = {bullet};
        
        // Run collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that the enemy tank took damage
        assertTrue("Enemy tank should have taken damage", enemy.getHealth() < 100);
    }

    /**
     * Test one small core rule: score update.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Record initial score
        int initialScore = scoreBoard.getScore();
        
        // Update the score
        scoreBoard.updateScore();
        
        // Verify that the score increased
        assertEquals("Score should have increased by 10", 
                     initialScore + 10, scoreBoard.getScore());
    }
}