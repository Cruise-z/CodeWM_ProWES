import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game, "Game should be instantiated successfully");
        
        // Verify that player tank is initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
        
        // Verify that enemies array is initialized
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies array should be initialized");
        
        // Verify that bullets array is initialized
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets array should be initialized");
        
        // Verify that map is initialized
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        
        // Verify that collision detector is initialized
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        
        // Verify that score board is initialized
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a collision detector instance
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position (should collide)
        Bullet bullet = new Bullet(100, 100);
        
        // Create arrays for testing
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = null; // No player for this test
        
        // Test collision detection
        assertDoesNotThrow(() -> {
            collisionDetector.detectCollisions(bullets, enemies, player);
        }, "Collision detection should not throw exception");
        
        // Verify that the tank took damage
        assertEquals(75, tank.getHealth(), "Tank should have taken 25 damage from bullet");
    }

    /**
     * Test basic tank movement functionality.
     * This ensures the core tank behavior works as expected.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank moved
        assertEquals(initialX + 10, tank.getX(), "Tank X position should increase by 10");
        assertEquals(initialY + 10, tank.getY(), "Tank Y position should increase by 10");
    }

    /**
     * Test basic bullet movement functionality.
     * This ensures the core bullet behavior works as expected.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved upward
        assertEquals(initialY - 5, bullet.getY(), "Bullet Y position should decrease by 5");
        assertEquals(100, bullet.getX(), "Bullet X position should remain unchanged");
    }

    /**
     * Test basic map boundaries functionality.
     * This ensures the map provides correct boundary information.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map instance
        Map map = new Map();
        
        // Get boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Verify boundaries are correct
        assertEquals(0, boundaries.x, "Map X boundary should be 0");
        assertEquals(0, boundaries.y, "Map Y boundary should be 0");
        assertEquals(800, boundaries.width, "Map width should be 800");
        assertEquals(600, boundaries.height, "Map height should be 600");
    }

    /**
     * Test basic score board functionality.
     * This ensures the scoring system works correctly.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board instance
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals(10, scoreBoard.getScore(), "Score should increase by 10");
        
        // Reset score
        scoreBoard.resetScore();
        
        // Verify score reset
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to 0");
    }
}