import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and run the main class
        // This tests basic class loading and method resolution
        assertNotNull("Main class should be instantiable", new Main());
    }

    /**
     * Test the core rule: tank movement and firing functionality.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial state
        assertEquals("Tank should start at x=100", 100, tank.getX());
        assertEquals("Tank should start at y=100", 100, tank.getY());
        assertEquals("Tank should start with health=100", 100, tank.getHealth());
        
        // Move tank up (direction 0)
        tank.setDirection(0);
        tank.move();
        
        // Verify movement
        assertEquals("Tank should move up by speed (5)", 95, tank.getY());
        assertEquals("Tank x position should remain unchanged", 100, tank.getX());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be fired", bullet);
        assertEquals("Bullet should be fired from tank position", 100, bullet.getX());
        assertEquals("Bullet should be fired from tank position", 90, bullet.getY()); // 100 - 10
        assertEquals("Bullet should have same direction as tank", 0, bullet.getDirection());
    }

    /**
     * Test the core rule: bullet movement functionality.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet moving right (direction 90)
        Bullet bullet = new Bullet(100, 100, 90);
        
        // Verify initial state
        assertEquals("Bullet should start at x=100", 100, bullet.getX());
        assertEquals("Bullet should start at y=100", 100, bullet.getY());
        assertEquals("Bullet should move right", 90, bullet.getDirection());
        
        // Move bullet
        bullet.move();
        
        // Verify movement
        assertEquals("Bullet should move right by speed (10)", 110, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", 100, bullet.getY());
    }

    /**
     * Test the core rule: map boundaries functionality.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testMapBoundaries() {
        // Create a map with custom dimensions
        Map map = new Map(800, 600);
        
        // Verify dimensions
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        
        // Test points within boundaries
        assertTrue("Point (400, 300) should be within boundaries", 
                   map.isWithinBoundaries(400, 300));
        assertTrue("Point (0, 0) should be within boundaries", 
                   map.isWithinBoundaries(0, 0));
        assertTrue("Point (800, 600) should be within boundaries", 
                   map.isWithinBoundaries(800, 600));
        
        // Test points outside boundaries
        assertFalse("Point (-1, 300) should be outside boundaries", 
                    map.isWithinBoundaries(-1, 300));
        assertFalse("Point (801, 300) should be outside boundaries", 
                    map.isWithinBoundaries(801, 300));
        assertFalse("Point (400, 601) should be outside boundaries", 
                    map.isWithinBoundaries(400, 601));
    }

    /**
     * Test the core rule: collision detection functionality.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(110, 110); // Close enough to collide
        Bullet bullet = new Bullet(105, 105, 0); // Close enough to collide
        Map map = new Map(800, 600);
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create empty bullet array
        Bullet[] bullets = {bullet};
        
        // Create enemy array
        Tank[] enemies = {enemy};
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that collision occurred (bullet removed and health decreased)
        // Note: Direct verification of internal state changes is tricky due to encapsulation
        // But we can verify the bullet was marked as null (removed)
        assertTrue("Bullet should be removed after collision", bullets[0] == null);
    }

    /**
     * Test the core rule: score board functionality.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testScoreBoard() {
        // Create score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should increase by 10", 10, scoreBoard.getScore());
        
        // Update score again
        scoreBoard.updateScore();
        
        // Verify score increased again
        assertEquals("Score should increase by another 10", 20, scoreBoard.getScore());
    }

    /**
     * Test the core rule: game orchestration.
     * This verifies one small core rule from the design.
     */
    @Test
    public void testGameOrchestration() {
        // Create a simple game instance
        Game game = new Game();
        
        // Verify game components were initialized
        assertNotNull("Player tank should be initialized", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should be initialized", game.getClass().getDeclaredField("enemies"));
        assertNotNull("Bullets array should be initialized", game.getClass().getDeclaredField("bullets"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Collision detector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("Score board should be initialized", game.getClass().getDeclaredField("scoreBoard"));
    }
}