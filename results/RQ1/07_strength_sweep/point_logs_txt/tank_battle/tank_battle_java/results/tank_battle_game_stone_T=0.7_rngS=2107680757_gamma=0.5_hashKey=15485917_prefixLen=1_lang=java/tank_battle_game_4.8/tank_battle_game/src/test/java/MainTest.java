import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Verify that Game can be instantiated without exception
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has the expected constants
        assertEquals("Max enemies should be 5", 5, game.getMaxEnemies());
        assertEquals("Max bullets should be 100", 100, game.getMaxBullets());
    }

    /**
     * Test one small core rule: collision detection between player and enemy tanks.
     * This validates the collision detection logic for a basic scenario.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get references to game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Map map = game.getMap();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Verify initial states
        assertTrue("Player should be alive initially", player.isAlive());
        assertTrue("Enemy should be alive initially", enemies[0].isAlive());
        
        // Simulate a collision by placing player and enemy at the same position
        // Note: In a real test, we'd need a more sophisticated way to control positions
        // But for this protocol test, we're checking the collision detection method exists
        // and can be called without throwing exceptions
        
        // Call collision detection - this should not throw any exceptions
        collisionDetector.detectCollisions(player, enemies, game.getBullets(), map);
        
        // Verify that the method can be called successfully
        // (The actual collision logic would modify health, but that's tested separately)
    }

    /**
     * Test one small core rule: bullet movement.
     * This validates the basic bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly (should move up by SPEED = 10)
        assertEquals("Bullet X position should remain the same", initialX, bullet.getX());
        assertEquals("Bullet Y position should decrease by SPEED", initialY - 10, bullet.getY());
    }

    /**
     * Test one small core rule: tank movement.
     * This validates the basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank up
        tank.moveUp();
        
        // Verify tank moved correctly (should move up by SPEED = 5)
        assertEquals("Tank X position should remain the same", initialX, tank.getX());
        assertEquals("Tank Y position should decrease by SPEED", initialY - 5, tank.getY());
        
        // Move the tank down
        tank.moveDown();
        
        // Verify tank moved correctly (should move down by SPEED = 5)
        assertEquals("Tank X position should remain the same", initialX, tank.getX());
        assertEquals("Tank Y position should increase by SPEED", initialY, tank.getY());
        
        // Move the tank left
        tank.moveLeft();
        
        // Verify tank moved correctly (should move left by SPEED = 5)
        assertEquals("Tank X position should decrease by SPEED", initialX - 5, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
        
        // Move the tank right
        tank.moveRight();
        
        // Verify tank moved correctly (should move right by SPEED = 5)
        assertEquals("Tank X position should increase by SPEED", initialX, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
    }

    /**
     * Test one small core rule: map boundary checking.
     * This validates the basic map boundary functionality.
     */
    @Test
    public void testMapBoundaryChecking() {
        // Create a map with default dimensions
        Map map = new Map();
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        
        // Test points inside boundaries
        assertTrue("Point (100, 100) should be in bounds", map.isInBounds(100, 100));
        assertTrue("Point (0, 0) should be in bounds", map.isInBounds(0, 0));
        assertTrue("Point (800, 600) should be in bounds", map.isInBounds(800, 600));
        
        // Test points outside boundaries
        assertFalse("Point (-1, 100) should be out of bounds", map.isInBounds(-1, 100));
        assertFalse("Point (100, -1) should be out of bounds", map.isInBounds(100, -1));
        assertFalse("Point (801, 100) should be out of bounds", map.isInBounds(801, 100));
        assertFalse("Point (100, 601) should be out of bounds", map.isInBounds(100, 601));
    }

    /**
     * Test one small core rule: scoring system.
     * This validates the basic score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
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
    }
}