import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game, "Game instance should not be null");
        
        // Test that player tank is initialized
        Tank player = game.getPlayer(); // This method needs to be added to Game class
        assertNotNull(player, "Player tank should not be null");
        
        // Test that enemies are initialized
        Tank[] enemies = game.getEnemies(); // This method needs to be added to Game class
        assertNotNull(enemies, "Enemies array should not be null");
        assertTrue(enemies.length > 0, "Enemies array should not be empty");
        
        // Test that map is initialized
        Map map = game.getMap(); // This method needs to be added to Game class
        assertNotNull(map, "Map should not be null");
        
        // Test that collision detector is initialized
        CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
        assertNotNull(collisionDetector, "Collision detector should not be null");
        
        // Test that score board is initialized
        ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
        assertNotNull(scoreBoard, "Score board should not be null");
    }

    /**
     * Test one small core rule: collision detection between tank and bullet.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a test tank at position (100, 100)
        Tank tank = new Tank(100, 100, 50);
        
        // Create a test bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map for testing
        Map map = new Map(800, 600);
        
        // Create a simple game instance for testing
        Game game = new Game();
        
        // Test the collision detection logic directly
        // Since we don't have access to the internal arrays, we'll test the core logic
        
        // Create a bullet that should collide with the tank
        Bullet collidingBullet = new Bullet(110, 110); // Within collision range
        
        // Create a bullet that should NOT collide with the tank
        Bullet nonCollidingBullet = new Bullet(200, 200); // Outside collision range
        
        // Test collision detection for the colliding bullet
        boolean isColliding = collisionDetector.isColliding(tank, collidingBullet);
        assertTrue(isColliding, "Bullet should collide with tank at close proximity");
        
        // Test collision detection for the non-colliding bullet
        boolean isNotColliding = collisionDetector.isColliding(tank, nonCollidingBullet);
        assertFalse(isNotColliding, "Bullet should not collide with tank at distance");
    }
}