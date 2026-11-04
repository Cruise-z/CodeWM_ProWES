import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has a valid state
        assertFalse("Game should not be running initially", game.isRunning());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates a fundamental game mechanic.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a simple scenario for testing
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Positioned to collide with tank
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Since we're testing the core rule, we directly test the collision method
        boolean collision = detector.isColliding(bullet, tank);
        
        // Verify that collision is detected correctly
        assertTrue("Bullet and tank should be colliding", collision);
        
        // Test non-collision case
        Bullet bullet2 = new Bullet(200, 200); // Positioned far from tank
        boolean noCollision = detector.isColliding(bullet2, tank);
        
        // Verify that no collision occurs
        assertFalse("Bullet and tank should not be colliding", noCollision);
    }
}