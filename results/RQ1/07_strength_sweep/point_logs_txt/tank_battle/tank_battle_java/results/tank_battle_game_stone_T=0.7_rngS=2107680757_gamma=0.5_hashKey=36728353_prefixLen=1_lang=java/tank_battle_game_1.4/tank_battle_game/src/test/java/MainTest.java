import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInstantiation() {
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull("Game instance should not be null", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Test core rule: tank movement updates position.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testTankMovementUpdatesPosition() {
        // Create a tank at initial position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify position has changed
        assertTrue("Tank X position should increase after move", tank.getX() > initialX);
        assertTrue("Tank Y position should increase after move", tank.getY() > initialY);
    }

    /**
     * Test core rule: bullet movement updates position.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletMovementUpdatesPosition() {
        // Create a bullet at initial position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify position has changed (should decrease since going up)
        assertTrue("Bullet Y position should decrease after move", bullet.getY() < initialY);
    }

    /**
     * Test core rule: collision detection works for tank and map boundaries.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testTankCollisionWithMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Create a tank positioned outside map boundaries
        Tank tank = new Tank(-10, -10);
        
        // Get map boundaries
        Map.Rectangle bounds = map.getBoundaries();
        
        // Check that tank is initially outside boundaries
        assertTrue("Tank should start outside map boundaries (x)", tank.getX() < bounds.getX());
        assertTrue("Tank should start outside map boundaries (y)", tank.getY() < bounds.getY());
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Perform collision check
        collisionDetector.checkTankMapCollision(tank, bounds);
        
        // Verify tank was moved back inside boundaries
        assertEquals("Tank X should be at map boundary", bounds.getX(), tank.getX());
        assertEquals("Tank Y should be at map boundary", bounds.getY(), tank.getY());
    }

    /**
     * Test core rule: score updates correctly.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify score increased
        assertEquals("Score should have increased by 1", initialScore + 1, scoreBoard.getScore());
    }
}