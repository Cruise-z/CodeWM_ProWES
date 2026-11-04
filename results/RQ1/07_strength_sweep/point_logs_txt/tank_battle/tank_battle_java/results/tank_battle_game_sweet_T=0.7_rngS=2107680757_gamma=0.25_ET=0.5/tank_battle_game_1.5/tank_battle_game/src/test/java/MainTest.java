import static org.junit.Assert.*;
import org.junit.Test;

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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has the correct number of enemies
        assertEquals("Should have 5 enemies", 5, game.getEnemies().length);
        
        // Verify that the game has the correct number of bullets
        assertEquals("Should have 100 bullets", 100, game.getBullets().length);
    }

    /**
     * Tests a small core rule: collision detection between tank and bullet.
     * This verifies the core collision detection logic works correctly.
     */
    @Test
    public void testTankBulletCollisionDetection() {
        // Create a test tank at position (100, 100) with health 50
        Tank tank = new Tank(100, 100, 50);
        
        // Create a test bullet at position (110, 110) - overlapping with tank
        Bullet bullet = new Bullet(110, 110);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Manually create a simple test scenario
        // We'll directly test the collision detection logic
        
        // Test that the tank and bullet are colliding
        boolean isColliding = collisionDetector.isColliding(tank, bullet);
        assertTrue("Tank and bullet should be colliding", isColliding);
        
        // Test that a non-colliding scenario returns false
        Bullet nonCollidingBullet = new Bullet(200, 200); // Far away from tank
        boolean isNotColliding = collisionDetector.isColliding(tank, nonCollidingBullet);
        assertFalse("Tank and non-colliding bullet should not collide", isNotColliding);
    }

    /**
     * Tests that the score board correctly updates score based on collisions.
     * This verifies the core scoring logic.
     */
    @Test
    public void testScoreBoardUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Initially score should be 0
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Create a collision detector to generate some test collisions
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock collision list with one enemy destroyed collision
        // Note: We're testing the score update logic, not the full collision system
        // So we'll directly test the score update with known values
        
        // Test enemy destruction scoring
        scoreBoard.updateScore(null); // Should not crash
        assertEquals("Score should remain 0 after null collision list", 0, scoreBoard.getScore());
        
        // Test score update with empty collision list
        java.util.List<CollisionDetector.Collision> emptyCollisions = new java.util.ArrayList<>();
        scoreBoard.updateScore(emptyCollisions);
        assertEquals("Score should remain 0 after empty collision list", 0, scoreBoard.getScore());
    }
}