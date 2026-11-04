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
        
        // Test that the game can run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game.run() should not throw exceptions");
    }

    /**
     * Tests core collision detection logic.
     * This verifies one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple game scenario
        Game game = new Game();
        
        // Get the player tank and move it to a known position
        Tank player = game.getPlayer();
        player.move(); // Move once to have a predictable position
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        assertNotNull(bullet, "Player should be able to fire a bullet");
        
        // Move the bullet to a position that should collide with the player
        // Player starts at (100, 100), moves right by 10, so now at (110, 100)
        // Bullet starts at (100, 100), moves right by 5, so now at (105, 100)
        // With size 20x20, they should collide when bullet is at (110, 100) or earlier
        bullet.move(); // Move bullet to (110, 100) - should collide with player at (110, 100)
        
        // Run collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify that the player's health was reduced due to collision
        // Player starts with 100 health, should be reduced by 10 after collision
        assertEquals(90, player.getHealth(), "Player health should decrease after collision");
    }
}