/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by creating a game instance and verifying its initialization.
     */
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should not be null";
        
        // Verify player tank is initialized
        assert game.getPlayer() != null : "Player tank should not be null";
        
        // Verify enemies array is initialized
        assert game.getEnemies() != null : "Enemies array should not be null";
        
        // Verify map is initialized
        assert game.getMap() != null : "Map should not be null";
        
        // Verify collision detector is initialized
        assert game.getCollisionDetector() != null : "Collision detector should not be null";
        
        // Verify score board is initialized
        assert game.getScoreBoard() != null : "Score board should not be null";
    }
    
    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    public void testBulletTankCollision() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (105, 105) - within collision radius
        Tank tank = new Tank(105, 105);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Check if they collide (should be true due to distance of 5 units, less than collision radius of 10)
        boolean result = collisionDetector.isColliding(bullet, tank);
        
        // Assert that collision is detected
        assert result : "Bullet and tank should collide when distance is less than collision radius";
        
        // Create another tank at position (120, 120) - outside collision radius
        Tank tank2 = new Tank(120, 120);
        
        // Check if they collide (should be false due to distance of 20 units, equal to collision radius)
        boolean result2 = collisionDetector.isColliding(bullet, tank2);
        
        // Assert that no collision occurs
        assert !result2 : "Bullet and tank should not collide when distance equals collision radius";
    }
}