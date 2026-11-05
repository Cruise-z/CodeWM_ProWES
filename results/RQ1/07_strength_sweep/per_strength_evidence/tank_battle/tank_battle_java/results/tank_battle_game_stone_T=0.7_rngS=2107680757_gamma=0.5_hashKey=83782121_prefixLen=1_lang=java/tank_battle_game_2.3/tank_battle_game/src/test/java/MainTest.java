import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should not be null");
        assertNotNull(game.getEnemies(), "Enemies array should not be null");
        assertNotNull(game.getMap(), "Map should not be null");
        assertNotNull(game.getCollisionDetector(), "Collision detector should not be null");
        assertNotNull(game.getScoreBoard(), "Score board should not be null");
        
        // Verify initial state
        assertEquals(100, game.getPlayer().getHealth(), "Player should start with 100 health");
        assertEquals(2, game.getEnemies().length, "Should have 2 enemies");
        assertArrayEquals(new Tank[]{new Tank(500, 500), new Tank(300, 200)}, 
                         game.getEnemies(), "Enemies should be initialized correctly");
        
        // Test that we can call run without exceptions
        assertDoesNotThrow(() -> game.run(), "Game run method should not throw exceptions");
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This verifies the collision detection functionality works as expected.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and bullet that are close enough to collide
        Tank testTank = new Tank(100, 100);
        Bullet testBullet = new Bullet(115, 100); // Within collision threshold
        
        // Manually set up the game state to test collision
        // We need to directly access internals for this test
        Tank[] enemies = {testTank};
        game = new Game(); // Reset to default state
        // Override enemies array with our test tank
        try {
            var enemiesField = Game.class.getDeclaredField("enemies");
            enemiesField.setAccessible(true);
            enemiesField.set(game, enemies);
            
            var bulletsField = Game.class.getDeclaredField("bullets");
            bulletsField.setAccessible(true);
            Bullet[] testBullets = {testBullet};
            bulletsField.set(game, testBullets);
            
        } catch (Exception e) {
            fail("Failed to set up test environment: " + e.getMessage());
        }
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the collision was detected and handled
        // Since we're testing the rule, we check if the tank's health changed
        assertEquals(90, testTank.getHealth(), "Tank health should decrease by 10 after collision");
    }
}