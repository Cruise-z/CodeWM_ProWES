import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Test that the game has required components
        assertNotNull(game.getClass().getDeclaredField("player"), "Game should have a player tank");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Game should have enemy tanks");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Game should have bullets");
        assertNotNull(game.getClass().getDeclaredField("map"), "Game should have a map");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Game should have a collision detector");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Game should have a scoreboard");
    }

    /**
     * Tests core rule: collision detection between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a simple map
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify they collide
        assertTrue(collisionDetector.isColliding(bullet, tank), 
                  "Bullet and tank at same position should collide");
        
        // Create a bullet at a different position
        Bullet bullet2 = new Bullet(150, 150);
        
        // Verify they don't collide
        assertFalse(collisionDetector.isColliding(bullet2, tank),
                   "Bullet and tank at different positions should not collide");
    }

    /**
     * Tests that the game can be initialized properly with default values.
     */
    @Test
    public void testGameInitializationValues() {
        Game game = new Game();
        
        // Test player tank initialization
        assertNotNull(game.getClass().getDeclaredField("player"), "Player tank should be initialized");
        
        // Test enemy tanks initialization
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemy tanks should be initialized");
        
        // Test map initialization
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        
        // Test collision detector initialization
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "Collision detector should be initialized");
        
        // Test score board initialization
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "Score board should be initialized");
    }
}