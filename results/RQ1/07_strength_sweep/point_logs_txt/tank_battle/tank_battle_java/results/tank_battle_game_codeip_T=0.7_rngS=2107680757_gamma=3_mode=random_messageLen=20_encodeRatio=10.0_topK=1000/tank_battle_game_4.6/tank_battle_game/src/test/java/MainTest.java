import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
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
        
        // Verify that the game was initialized properly
        assertNotNull("Game should be initialized", game);
        
        // Verify that game entities are properly created
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }
    
    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks can move and their positions change correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved
        assertEquals("Tank X position should increase by speed", 
                    originalX + Tank.SPEED, tank.getX());
        assertEquals("Tank Y position should increase by speed", 
                    originalY + Tank.SPEED, tank.getY());
    }
    
    /**
     * Tests bullet movement.
     * Verifies that bullets move in the correct direction.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved upward (negative Y direction)
        assertEquals("Bullet X position should remain the same", 
                    originalX, bullet.getX());
        assertEquals("Bullet Y position should decrease by speed", 
                    originalY - Bullet.SPEED, bullet.getY());
    }
    
    /**
     * Tests map boundaries.
     * Verifies that the map correctly reports whether points are within bounds.
     */
    @Test
    public void testMapBoundaries() {
        // Create a default map
        Map map = new Map();
        
        // Test point inside boundaries
        assertTrue("Point (400, 300) should be inside map boundaries", 
                  map.isInBounds(400, 300));
        
        // Test point outside boundaries (too high)
        assertFalse("Point (400, 700) should be outside map boundaries", 
                   map.isInBounds(400, 700));
        
        // Test point outside boundaries (too low)
        assertFalse("Point (400, -10) should be outside map boundaries", 
                   map.isInBounds(400, -10));
        
        // Test point outside boundaries (too far right)
        assertFalse("Point (900, 300) should be outside map boundaries", 
                   map.isInBounds(900, 300));
        
        // Test point outside boundaries (too far left)
        assertFalse("Point (-10, 300) should be outside map boundaries", 
                   map.isInBounds(-10, 300));
    }
    
    /**
     * Tests collision detection between tank and bullet.
     * This verifies one small core rule of collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a player tank
        Tank player = new Tank(100, 100, 100);
        
        // Create a bullet at the same position as the tank
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create mock arrays for testing
        Tank[] enemies = {null};
        Bullet[] bullets = {bullet};
        Map map = new Map();
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Get collisions
        java.util.List<CollisionDetector.Collision> collisions = collisionDetector.getCollisions();
        
        // Verify that a collision was detected
        assertFalse("Should have at least one collision", collisions.isEmpty());
        
        // Verify the collision type
        CollisionDetector.Collision collision = collisions.get(0);
        assertEquals("Collision type should be BULLET_ENEMY", 
                    CollisionDetector.CollisionType.BULLET_ENEMY, collision.getType());
    }
    
    /**
     * Tests score updates.
     * Verifies that the score board correctly updates based on collisions.
     */
    @Test
    public void testScoreUpdates() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Create a collision list with one bullet-enemy collision
        java.util.List<CollisionDetector.Collision> collisions = new java.util.ArrayList<>();
        CollisionDetector.Collision collision = new CollisionDetector.Collision(
            CollisionDetector.CollisionType.BULLET_ENEMY, 
            new Tank(100, 100, 100), 
            new Tank(150, 150, 100)
        );
        collisions.add(collision);
        
        // Update score
        scoreBoard.updateScore(collisions);
        
        // Verify score increased by 100 points
        assertEquals("Score should increase by 100 for bullet-enemy collision", 
                    100, scoreBoard.getScore());
    }
}