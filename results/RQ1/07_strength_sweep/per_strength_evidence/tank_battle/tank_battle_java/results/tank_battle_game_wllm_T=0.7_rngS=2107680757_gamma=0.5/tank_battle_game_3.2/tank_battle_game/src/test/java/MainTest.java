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
        
        // Verify bullet gets removed after collision (through the game's removeBullet method)
        try {
            game.getClass().getMethod("removeBullet", int.class).invoke(game, 0);
        } catch (Exception e) {
            fail("Failed to invoke removeBullet method: " + e.getMessage());
        }
        
        // Verify bullet was removed
        assertNull(bullets[0], "Bullet should be removed after collision");
    }

    /**
     * Tests basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move tank
        tank.move();
        
        // Verify tank moved correctly
        assertEquals(originalX + 10, tank.getX(), "Tank X position should increase by move distance");
        assertEquals(originalY, tank.getY(), "Tank Y position should remain unchanged");
    }

    /**
     * Tests basic bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals(originalX, bullet.getX(), "Bullet X position should remain unchanged");
        assertEquals(originalY - 15, bullet.getY(), "Bullet Y position should decrease by move distance");
    }

    /**
     * Tests that the game initializes enemies correctly.
     */
    @Test
    public void testEnemyInitialization() {
        Game game = new Game();
        
        // Get reference to enemies array
        try {
            game.getClass().getDeclaredField("enemies").setAccessible(true);
            Object[] enemies = (Object[]) game.getClass().getDeclaredField("enemies").get(game);
            
            assertNotNull(enemies, "Enemies array should not be null");
            assertEquals(10, enemies.length, "Should have 10 enemies");
            
            // Verify that enemies were created
            for (int i = 0; i < enemies.length; i++) {
                assertNotNull(enemies[i], "Enemy " + i + " should be initialized");
            }
        } catch (Exception e) {
            fail("Failed to access enemies field: " + e.getMessage());
        }
    }

    /**
     * Tests basic game score functionality.
     */
    @Test
    public void testScoreBoardFunctionality() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        scoreBoard.addScore(100);
        assertEquals(100, scoreBoard.getScore(), "Score should be updated after adding points");
        
        scoreBoard.addScore(50);
        assertEquals(150, scoreBoard.getScore(), "Score should accumulate correctly");
    }

    /**
     * Tests that the map boundaries are correctly defined.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        
        assertEquals(800, map.getWidth(), "Default map width should be 800");
        assertEquals(600, map.getHeight(), "Default map height should be 600");
        
        // Test boundaries array
        int[] boundaries = map.getBoundaries();
        assertEquals(0, boundaries[0], "Boundary X should be 0");
        assertEquals(0, boundaries[1], "Boundary Y should be 0");
        assertEquals(800, boundaries[2], "Boundary width should be 800");
        assertEquals(600, boundaries[3], "Boundary height should be 600");
    }
}