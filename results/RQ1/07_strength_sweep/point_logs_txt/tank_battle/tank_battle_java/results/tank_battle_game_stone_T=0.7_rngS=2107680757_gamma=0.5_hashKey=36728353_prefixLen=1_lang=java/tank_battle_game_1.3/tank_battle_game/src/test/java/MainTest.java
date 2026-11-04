import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertEquals("There should be 5 enemies", 5, enemies.length);
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy at index " + i + " should be initialized", enemies[i]);
        }
    }

    /**
     * Test core rule: Tank movement and firing functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Initial X position should be 100", 100, tank.getX());
        assertEquals("Initial Y position should be 100", 100, tank.getY());
        assertEquals("Initial health should be 100", 100, tank.getHealth());
        
        // Move the tank
        tank.move();
        
        // Verify position after moving
        assertEquals("After moving, X position should be 105", 105, tank.getX());
        assertEquals("After moving, Y position should remain 100", 100, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assertNotNull("Bullet should be created when firing", bullet);
        assertEquals("Bullet X position should match tank's X", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank's Y", 100, bullet.getY());
    }

    /**
     * Test core rule: Bullet movement.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Initial X position should be 100", 100, bullet.getX());
        assertEquals("Initial Y position should be 100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after moving
        assertEquals("After moving, X position should be 110", 110, bullet.getX());
        assertEquals("After moving, Y position should remain 100", 100, bullet.getY());
    }

    /**
     * Test core rule: Map boundaries.
     * This verifies one small core rule.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Get boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries
        assertNotNull("Boundaries should not be null", boundaries);
        assertEquals("Map width should be 800", 800, boundaries.width);
        assertEquals("Map height should be 600", 600, boundaries.height);
        assertEquals("Map x should be 0", 0, boundaries.x);
        assertEquals("Map y should be 0", 0, boundaries.y);
    }

    /**
     * Test core rule: Collision detection between tank and map boundaries.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMapCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a tank near the boundary
        Tank tank = new Tank(790, 300); // Near right boundary
        
        // Verify initial health
        assertEquals("Initial health should be 100", 100, tank.getHealth());
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Simulate collision detection
        collisionDetector.detectCollisions(tank, new Tank[0], new Bullet[0], map);
        
        // Verify that tank health decreased due to collision
        // Note: This is a simplified test - actual collision handling would be more complex
        assertTrue("Tank health should be reduced due to boundary collision", tank.getHealth() < 100);
    }

    /**
     * Test core rule: Score board functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreBoardFunctionality() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Add points
        scoreBoard.addPoints(100);
        assertEquals("Score should be 100 after adding 100 points", 100, scoreBoard.getScore());
        
        // Subtract points
        scoreBoard.subtractPoints(50);
        assertEquals("Score should be 50 after subtracting 50 points", 50, scoreBoard.getScore());
        
        // Set score directly
        scoreBoard.setScore(200);
        assertEquals("Score should be 200 after setting to 200", 200, scoreBoard.getScore());
    }
}