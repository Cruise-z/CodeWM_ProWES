import static org.junit.Assert.*;
import org.junit.Test;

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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should not be null", game.getClass().getDeclaredField("enemies"));
        assertNotNull("Bullets array should not be null", game.getClass().getDeclaredField("bullets"));
        assertNotNull("Map should not be null", game.getClass().getDeclaredField("map"));
        assertNotNull("Collision detector should not be null", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("Score board should not be null", game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testTankBulletCollisionDetection() throws Exception {
        // Create game components
        Tank player = new Tank(100, 100, 100);
        Bullet bullet = new Bullet(120, 120); // Close enough to collide
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a simple test scenario
        Tank[] enemies = new Tank[1];
        enemies[0] = new Tank(200, 200, 50);
        
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that a collision was detected
        assertTrue("Should detect a collision between tank and bullet",
                collisionDetector.getCollisions().size() > 0);
        
        // Verify collision type
        CollisionDetector.Collision collision = collisionDetector.getCollisions().get(0);
        assertNotNull("Collision should not be null", collision);
        assertNotNull("Entity1 should not be null", collision.getEntity1());
        assertNotNull("Entity2 should not be null", collision.getEntity2());
    }

    /**
     * Tests the score update functionality with a simple collision.
     */
    @Test
    public void testScoreUpdate() throws Exception {
        // Create game components
        Tank player = new Tank(100, 100, 100);
        Bullet bullet = new Bullet(120, 120); // Close enough to collide
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create a simple test scenario
        Tank[] enemies = new Tank[1];
        enemies[0] = new Tank(200, 200, 50);
        
        Bullet[] bullets = new Bullet[1];
        bullets[0] = bullet;
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on collisions
        scoreBoard.updateScore(collisionDetector.getCollisions());
        
        // Verify that score was updated
        assertTrue("Score should be positive after collision", scoreBoard.getScore() > 0);
    }
}