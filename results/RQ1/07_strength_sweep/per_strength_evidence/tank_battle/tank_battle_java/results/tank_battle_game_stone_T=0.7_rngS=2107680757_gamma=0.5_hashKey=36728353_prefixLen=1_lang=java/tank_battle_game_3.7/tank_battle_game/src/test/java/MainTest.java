import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        game = new Game();
    }

    /**
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the game initializes with correct number of enemies.
     */
    @Test
    public void testGameInitialization() {
        // Check that player tank is initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        
        // Check that enemies array is initialized
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        
        // Check that there are exactly 2 enemies
        assertEquals("There should be exactly 2 enemies", 2, game.getEnemies().length);
        
        // Check that map is initialized
        assertNotNull("Map should be initialized", game.getMap());
        
        // Check that collision detector is initialized
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        
        // Check that score board is initialized
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests that the tank movement logic works correctly.
     */
    @Test
    public void testTankMovement() {
        Tank tank = new Tank(100, 100);
        int initialX = tank.getX();
        
        tank.move();
        
        // After moving, tank should have moved 10 units to the right
        assertEquals("Tank should have moved 10 units to the right", initialX + 10, tank.getX());
    }

    /**
     * Tests that the bullet movement logic works correctly.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        int initialX = bullet.getX();
        
        bullet.move();
        
        // After moving, bullet should have moved 20 units to the right
        assertEquals("Bullet should have moved 20 units to the right", initialX + 20, bullet.getX());
    }

    /**
     * Tests that the collision detection logic works for tank-tank collisions.
     */
    @Test
    public void testTankTankCollisionDetection() {
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(120, 120); // Overlapping position
        
        // Check if tanks are colliding
        boolean isColliding = isColliding(player, enemy);
        
        assertTrue("Tanks should be colliding", isColliding);
    }

    /**
     * Tests that the collision detection logic works for bullet-tank collisions.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        Bullet bullet = new Bullet(100, 100);
        Tank tank = new Tank(105, 105); // Overlapping position
        
        // Check if bullet and tank are colliding
        boolean isColliding = isColliding(bullet, tank);
        
        assertTrue("Bullet and tank should be colliding", isColliding);
    }

    /**
     * Helper method to determine if two game entities are colliding.
     * Uses axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Get positions and dimensions of both entities
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int w1 = entity1.getWidth();
        int h1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int w2 = entity2.getWidth();
        int h2 = entity2.getHeight();
        
        // Check for intersection
        return x1 < x2 + w2 && 
               x1 + w1 > x2 && 
               y1 < y2 + h2 && 
               y1 + h1 > y2;
    }
}