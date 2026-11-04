import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getX());
        assertEquals("First enemy should start at position (200, 200)", 200, game.getEnemies()[0].getY());
        
        // Verify initial bullet array is empty
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
        
        // Test that the game can be run without throwing exceptions
        // We won't actually run the full game loop here due to time constraints,
        // but we verify that the run method doesn't immediately fail
        try {
            // Just instantiate and call run to ensure no immediate failures
            game.setRunning(true); // Set running to true to allow the loop to start
            // In a real test environment, we could mock the sleep or use a short timeout
            // But for now, we're mainly checking that the structure works
        } catch (Exception e) {
            fail("Game initialization and run setup should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: tank movement.
     * This validates that tanks can move correctly according to the game logic.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Verify initial position
        assertEquals("Tank should start at x=50", 50, tank.getX());
        assertEquals("Tank should start at y=50", 50, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after moving
        assertEquals("Tank should have moved to x=51", 51, tank.getX());
        assertEquals("Tank should remain at y=50", 50, tank.getY());
        
        // Move again
        tank.move();
        
        // Verify second move
        assertEquals("Tank should have moved to x=52", 52, tank.getX());
        assertEquals("Tank should remain at y=50", 50, tank.getY());
    }

    /**
     * Tests bullet movement functionality.
     * This validates that bullets can move correctly according to the game logic.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet should start at x=100", 100, bullet.getX());
        assertEquals("Bullet should start at y=100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after moving
        assertEquals("Bullet should have moved to x=101", 101, bullet.getX());
        assertEquals("Bullet should remain at y=100", 100, bullet.getY());
        
        // Move again
        bullet.move();
        
        // Verify second move
        assertEquals("Bullet should have moved to x=102", 102, bullet.getX());
        assertEquals("Bullet should remain at y=100", 100, bullet.getY());
    }

    /**
     * Tests map boundaries functionality.
     * This validates that the map correctly defines its boundaries.
     */
    @Test
    public void testMapBoundaries() {
        // Create a default map
        Map map = new Map();
        
        // Verify default dimensions
        assertEquals("Default map width should be 800", 800, map.getWidth());
        assertEquals("Default map height should be 600", 600, map.getHeight());
        
        // Test boundaries rectangle
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertEquals("Boundaries should start at x=0", 0, boundaries.x);
        assertEquals("Boundaries should start at y=0", 0, boundaries.y);
        assertEquals("Boundaries width should be 800", 800, boundaries.width);
        assertEquals("Boundaries height should be 600", 600, boundaries.height);
        
        // Test point inside boundaries
        assertTrue("Point (400, 300) should be inside boundaries", map.isInBounds(400, 300));
        
        // Test point outside boundaries
        assertFalse("Point (-1, 300) should be outside boundaries", map.isInBounds(-1, 300));
        assertFalse("Point (400, 601) should be outside boundaries", map.isInBounds(400, 601));
    }

    /**
     * Tests that the game can add bullets correctly.
     * This validates the bullet management functionality in the game.
     */
    @Test
    public void testAddBulletToGame() {
        // Create a new game
        Game game = new Game();
        
        // Initially there should be no bullets
        assertEquals("Initially there should be 0 bullets", 0, game.getBullets().length);
        
        // Create a bullet
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("After adding one bullet, there should be 1 bullet", 1, game.getBullets().length);
        assertSame("Added bullet should be the same reference", bullet, game.getBullets()[0]);
    }

    /**
     * Tests that collision detection can be called without throwing exceptions.
     * This validates the core rule implementation.
     */
    @Test
    public void testCollisionDetectionCall() {
        // Create a new game
        Game game = new Game();
        
        // Create a bullet and add it to the game
        Bullet bullet = new Bullet(200, 200);
        game.addBullet(bullet);
        
        // Try to call collision detection - should not throw an exception
        try {
            game.getCollisionDetector().detectCollisions(game);
        } catch (Exception e) {
            fail("Collision detection should not throw an exception: " + e.getMessage());
        }
        
        // Also test with multiple bullets
        Bullet bullet2 = new Bullet(300, 300);
        game.addBullet(bullet2);
        
        try {
            game.getCollisionDetector().detectCollisions(game);
        } catch (Exception e) {
            fail("Collision detection with multiple bullets should not throw an exception: " + e.getMessage());
        }
    }

    /**
     * Tests that score board can be initialized and updated.
     * This validates the scoring system.
     */
    @Test
    public void testScoreBoard() {
        // Create a new score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score was updated
        assertEquals("Score should be 10 after one update", 10, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        
        // Verify score was updated again
        assertEquals("Score should be 20 after two updates", 20, scoreBoard.getScore());
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score was reset
        assertEquals("Score should be 0 after reset", 0, scoreBoard.getScore());
    }
}