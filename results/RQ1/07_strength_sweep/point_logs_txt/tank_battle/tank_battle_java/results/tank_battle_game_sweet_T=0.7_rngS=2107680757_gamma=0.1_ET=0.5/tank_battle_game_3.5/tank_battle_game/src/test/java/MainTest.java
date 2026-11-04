import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game);
        
        // Test that we can access the player tank
        Tank player = game.getPlayer(); // This method needs to be added to Game class
        assertNotNull(player);
        
        // Test that we can access the map
        Map map = game.getMap(); // This method needs to be added to Game class
        assertNotNull(map);
        
        // Test that we can access the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
        assertNotNull(collisionDetector);
        
        // Test that we can access the score board
        ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
        assertNotNull(scoreBoard);
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a test tank at position (100, 100) with health 50
        Tank testTank = new Tank(100, 100, 50);
        
        // Create a test bullet at position (105, 105) - overlapping with tank
        Bullet testBullet = new Bullet(105, 105, 0, 0);
        
        // Create a map for boundaries
        Map map = new Map();
        
        // Create an array of enemies with one test enemy
        Tank[] enemies = new Tank[1];
        enemies[0] = testTank;
        
        // Create a bullet array with our test bullet
        Bullet[] bullets = new Bullet[1];
        bullets[0] = testBullet;
        
        // Create a player tank
        Tank player = new Tank(50, 50, 100);
        
        // Test the collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that the bullet was deactivated due to collision
        assertFalse(testBullet.isActive());
        
        // Verify that the tank took damage
        assertEquals(40, testTank.getHealth());
    }
}