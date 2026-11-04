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
        
        // Check that the tank's health decreases due to boundary collision
        int initialHealth = tank.getHealth();
        collisionDetector.checkTankMapCollision(tank, map);
        int finalHealth = tank.getHealth();
        
        // Verify that health decreased by 10 (as per collision logic)
        assertEquals("Tank health should decrease by 10 when hitting map boundary", 
                     initialHealth - 10, finalHealth);
    }
}