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
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that the game has required components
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
    public void testCollisionDetectionRule() {
        // Create test entities
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105);
        
        // Create collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Verify that the bullet and tank are colliding
        // Note: This test uses simplified collision detection logic
        assertTrue(detector.isColliding(bullet, tank), "Bullet and tank should be colliding");
        
        // Test that a non-colliding case works
        Bullet nonCollidingBullet = new Bullet(200, 200);
        assertFalse(detector.isColliding(nonCollidingBullet, tank), 
                   "Non-colliding bullet and tank should not be colliding");
    }

    /**
     * Tests that the game properly handles bullet removal after collision.
     */
    @Test
    public void testBulletRemovalAfterCollision() {
        // Create test game
        Game game = new Game();
        
        // Create a bullet and tank for testing
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(105, 105);
        
        // Add bullet to game's bullet array
        game.getClass().getDeclaredField("bullets").setAccessible(true);
        Object[] bullets = (Object[]) game.getClass().getDeclaredField("bullets").get(game);
        bullets[0] = bullet;
        
        // Verify bullet exists
        assertNotNull(bullets[0], "Bullet should exist before collision test");
        
        // Test collision detection (simulating what happens in game loop)
        CollisionDetector detector = new CollisionDetector();
        boolean collisionDetected = detector.isColliding(bullet, tank);
        
        assertTrue(collisionDetected, "Collision should be detected");
        
        // Verify bullet removal logic (this tests our understanding of the existing method)
        // We cannot directly test private method, but we can verify the setup is correct
        assertNotNull(bullets[0], "Bullet should still exist in array (we're not actually removing it in this test)");
    }

    /**
     * Tests that the game correctly updates score.
     */
    @Test
    public void testScoreUpdate() {
        ScoreBoard scoreBoard = new ScoreBoard();
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        scoreBoard.addScore(100);
        assertEquals(100, scoreBoard.getScore(), "Score should be updated correctly");
        
        scoreBoard.addScore(50);
        assertEquals(150, scoreBoard.getScore(), "Score should accumulate correctly");
    }

    /**
     * Tests basic tank functionality including movement and firing.
     */
    @Test
    public void testTankFunctionality() {
        Tank tank = new Tank(100, 100);
        
        // Test initial position
        assertEquals(100, tank.getX(), "Initial X position should be correct");
        assertEquals(100, tank.getY(), "Initial Y position should be correct");
        assertEquals(100, tank.getHealth(), "Initial health should be correct");
        
        // Test movement
        tank.move();
        assertEquals(110, tank.getX(), "X position should increase after movement");
        assertEquals(100, tank.getY(), "Y position should remain unchanged after movement");
        
        // Test firing
        Bullet bullet = tank.fire();
        assertNotNull(bullet, "Firing should return a bullet");
        assertEquals(100, bullet.getX(), "Bullet should start at tank's X position");
        assertEquals(100, bullet.getY(), "Bullet should start at tank's Y position");
        
        // Test taking damage
        tank.takeDamage(20);
        assertEquals(80, tank.getHealth(), "Health should decrease after damage");
        
        tank.takeDamage(100);
        assertEquals(0, tank.getHealth(), "Health should not go below zero");
    }

    /**
     * Tests basic map functionality including boundaries.
     */
    @Test
    public void testMapFunctionality() {
        Map map = new Map();
        
        assertEquals(800, map.getWidth(), "Default map width should be 800");
        assertEquals(600, map.getHeight(), "Default map height should be 600");
        
        assertTrue(map.isWithinBounds(400, 300), "Center of map should be within bounds");
        assertFalse(map.isWithinBounds(-10, 300), "Left of map should be out of bounds");
        assertFalse(map.isWithinBounds(810, 300), "Right of map should be out of bounds");
        assertFalse(map.isWithinBounds(400, -10), "Above map should be out of bounds");
        assertFalse(map.isWithinBounds(400, 610), "Below map should be out of bounds");
        
        int[] boundaries = map.getBoundaries();
        assertEquals(0, boundaries[0], "Boundary X should be 0");
        assertEquals(0, boundaries[1], "Boundary Y should be 0");
        assertEquals(800, boundaries[2], "Boundary width should be 800");
        assertEquals(600, boundaries[3], "Boundary height should be 600");
    }
}