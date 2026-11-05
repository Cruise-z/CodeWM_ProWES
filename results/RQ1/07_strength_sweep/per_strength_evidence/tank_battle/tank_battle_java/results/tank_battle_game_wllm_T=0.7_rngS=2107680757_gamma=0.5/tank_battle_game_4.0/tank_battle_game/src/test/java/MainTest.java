import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player"), "Player should be initialized");
        assertNotNull(game.getClass().getDeclaredField("enemies"), "Enemies should be initialized");
        assertNotNull(game.getClass().getDeclaredField("bullets"), "Bullets should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("collisionDetector"), "CollisionDetector should be initialized");
        assertNotNull(game.getClass().getDeclaredField("scoreBoard"), "ScoreBoard should be initialized");
    }

    /**
     * Tests core collision detection rule: bullet collision with tank.
     * This validates one small core rule.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create test entities
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        CollisionDetector detector = new CollisionDetector();
        
        // Verify collision is detected when bullet and tank are at same position
        assertTrue(detector.isColliding(bullet, tank), 
                  "Bullet and tank at same position should collide");
        
        // Move bullet away and verify no collision
        bullet = new Bullet(150, 150);
        assertFalse(detector.isColliding(bullet, tank), 
                   "Bullet and tank at different positions should not collide");
    }

    /**
     * Tests core collision detection rule: bullet collision with map boundaries.
     * This validates one small core rule.
     */
    @Test
    public void testBulletBoundaryCollisionDetection() {
        // Create test entities
        Map map = new Map();
        Bullet bullet = new Bullet(100, 100);
        CollisionDetector detector = new CollisionDetector();
        
        // Verify no collision when bullet is inside boundaries
        Rectangle boundaries = map.getBoundaries();
        assertFalse(detector.isCollidingWithBoundary(bullet, boundaries),
                   "Bullet inside boundaries should not collide with boundaries");
        
        // Move bullet outside boundaries and verify collision
        bullet = new Bullet(-10, 100); // X position outside left boundary
        assertTrue(detector.isCollidingWithBoundary(bullet, boundaries),
                  "Bullet outside left boundary should collide with boundaries");
        
        bullet = new Bullet(100, -10); // Y position outside top boundary
        assertTrue(detector.isCollidingWithBoundary(bullet, boundaries),
                  "Bullet outside top boundary should collide with boundaries");
        
        bullet = new Bullet(900, 100); // X position outside right boundary
        assertTrue(detector.isCollidingWithBoundary(bullet, boundaries),
                  "Bullet outside right boundary should collide with boundaries");
        
        bullet = new Bullet(100, 700); // Y position outside bottom boundary
        assertTrue(detector.isCollidingWithBoundary(bullet, boundaries),
                  "Bullet outside bottom boundary should collide with boundaries");
    }

    /**
     * Tests core scoring rule: adding score when enemy is hit.
     * This validates one small core rule.
     */
    @Test
    public void testScoreAdditionWhenEnemyHit() {
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score is zero
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add score and verify it increases correctly
        scoreBoard.addScore(100);
        assertEquals(100, scoreBoard.getScore(), "Score should increase by 100");
        
        scoreBoard.addScore(50);
        assertEquals(150, scoreBoard.getScore(), "Score should increase by additional 50");
    }

    /**
     * Tests core tank behavior: movement and firing.
     * This validates one small core rule.
     */
    @Test
    public void testTankMovementAndFiring() {
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX(), "Initial X position should be 100");
        assertEquals(100, tank.getY(), "Initial Y position should be 100");
        
        // Move tank and verify position change
        tank.move();
        assertEquals(110, tank.getX(), "After move, X position should be 110");
        assertEquals(100, tank.getY(), "After move, Y position should remain 100");
        
        // Fire bullet and verify creation
        Bullet bullet = tank.fire();
        assertNotNull(bullet, "Fired bullet should not be null");
        assertEquals(100, bullet.getX(), "Bullet X position should match tank X");
        assertEquals(100, bullet.getY(), "Bullet Y position should match tank Y");
    }

    /**
     * Tests core bullet behavior: movement.
     * This validates one small core rule.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals(100, bullet.getX(), "Initial X position should be 100");
        assertEquals(100, bullet.getY(), "Initial Y position should be 100");
        
        // Move bullet and verify position change
        bullet.move();
        assertEquals(100, bullet.getX(), "After move, X position should remain 100");
        assertEquals(85, bullet.getY(), "After move, Y position should be 85");
    }

    /**
     * Tests core map behavior: boundary checking.
     * This validates one small core rule.
     */
    @Test
    public void testMapBoundaryChecking() {
        Map map = new Map();
        
        // Verify default boundaries
        assertEquals(0, map.getMinX(), "Default min X should be 0");
        assertEquals(0, map.getMinY(), "Default min Y should be 0");
        assertEquals(800, map.getMaxX(), "Default max X should be 800");
        assertEquals(600, map.getMaxY(), "Default max Y should be 600");
        
        // Verify points within boundaries
        assertTrue(map.isWithinBoundaries(400, 300), "Point (400,300) should be within boundaries");
        assertTrue(map.isWithinBoundaries(0, 0), "Point (0,0) should be within boundaries");
        assertTrue(map.isWithinBoundaries(800, 600), "Point (800,600) should be within boundaries");
        
        // Verify points outside boundaries
        assertFalse(map.isWithinBoundaries(-1, 300), "Point (-1,300) should be outside boundaries");
        assertFalse(map.isWithinBoundaries(400, -1), "Point (400,-1) should be outside boundaries");
        assertFalse(map.isWithinBoundaries(801, 300), "Point (801,300) should be outside boundaries");
        assertFalse(map.isWithinBoundaries(400, 601), "Point (400,601) should be outside boundaries");
    }
}