import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Test that the game can be run (no exceptions thrown)
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exceptions");
    }

    /**
     * Tests core collision detection logic.
     * This verifies one small core rule: collision detection between tank and bullet.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance to access collision detector
        Game game = new Game();
        
        // Create a tank and bullet at the same position (should collide)
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify that the tank and bullet collide
        assertTrue(collisionDetector.isColliding(tank, bullet), 
                  "Tank and bullet at same position should collide");
        
        // Create a tank and bullet at different positions (should not collide)
        Tank tank2 = new Tank(100, 100);
        Bullet bullet2 = new Bullet(150, 150);
        
        // Verify that the tank and bullet do not collide
        assertFalse(collisionDetector.isColliding(tank2, bullet2), 
                   "Tank and bullet at different positions should not collide");
    }
}