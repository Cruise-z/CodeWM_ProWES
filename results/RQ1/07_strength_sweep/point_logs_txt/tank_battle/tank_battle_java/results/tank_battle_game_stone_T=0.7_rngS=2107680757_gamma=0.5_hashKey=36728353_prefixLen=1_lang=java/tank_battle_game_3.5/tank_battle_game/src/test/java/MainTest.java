import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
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
        assertNotNull("Game should be instantiated", game);
        
        // Test that the game can be run (no exceptions thrown)
        game.run();
    }

    /**
     * Tests core collision detection rule: tank-map boundary collision.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMapCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector from the game
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Create a tank positioned outside map boundaries
        Tank tank = new Tank(-10, -10); // Positioned outside the map
        
        // Create a map
        Map map = new Map();
        
        // Check that the tank's health decreases after collision detection
        int initialHealth = tank.getHealth();
        collisionDetector.detectCollisions(tank, new Tank[0], new Bullet[0], map);
        
        // The tank should have lost health due to boundary collision
        assertTrue("Tank health should decrease after boundary collision",
                tank.getHealth() < initialHealth);
    }
}