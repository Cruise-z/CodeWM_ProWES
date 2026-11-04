/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        
        // Verify player tank is created
        assert game.getPlayer() != null : "Player tank should be initialized";
        
        // Verify enemies array is created
        assert game.getEnemies() != null : "Enemies array should be initialized";
        
        // Verify bullets array is created
        assert game.getBullets() != null : "Bullets array should be initialized";
        
        // Verify map is created
        assert game.getMap() != null : "Map should be initialized";
        
        // Verify collision detector is created
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        
        // Verify score board is created
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests the core collision detection rule.
     * This verifies one small core rule implementation.
     */
    public void testCollisionDetectionRule() {
        // Create a collision detector instance
        CollisionDetector detector = new CollisionDetector();
        
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Test collision detection - should return true since they're at the same position
        boolean result = detector.isColliding(bullet, tank);
        assert result == true : "Bullet and tank at same position should collide";
        
        // Create a bullet at a position far away
        Bullet distantBullet = new Bullet(200, 200);
        
        // Test collision detection - should return false since they're far apart
        boolean result2 = detector.isColliding(distantBullet, tank);
        assert result2 == false : "Bullet and tank at different positions should not collide";
    }
}