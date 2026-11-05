/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring of the system.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new instance of the Game class
        Game game = new Game();
        
        // Verify that the game was initialized properly
        // Check that player tank exists
        assert game != null : "Game should be initialized";
        
        // Check that player tank exists
        assert game.getPlayer() != null : "Player tank should be initialized";
        
        // Check that enemies array is initialized
        assert game.getEnemies() != null : "Enemies array should be initialized";
        
        // Check that map is initialized
        assert game.getMap() != null : "Map should be initialized";
        
        // Check that collision detector is initialized
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        
        // Check that score board is initialized
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that a bullet can collide with a tank and cause damage.
     */
    public void testCollisionDetectionRule() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Create a bullet at position (120, 120) - within collision range
        Bullet bullet = new Bullet(120, 120);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create an array of enemies with our tank
        Tank[] enemies = {tank};
        
        // Create a player tank (not involved in this test but needed for method signature)
        Tank player = new Tank(50, 50);
        
        // Create empty bullet array for this test
        Bullet[] bullets = {bullet};
        
        // Store initial health
        int initialHealth = tank.getHealth();
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Verify that the tank took damage
        assert tank.getHealth() == initialHealth - 25 : "Tank should lose 25 health when hit";
        
        // Verify that the bullet was marked as hit
        assert bullet.isHit() : "Bullet should be marked as hit after collision";
    }

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring of the system.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        try {
            test.testGameInitializationAndBasicRun();
            System.out.println("testGameInitializationAndBasicRun PASSED");
        } catch (AssertionError e) {
            System.out.println("testGameInitializationAndBasicRun FAILED: " + e.getMessage());
        }
        
        try {
            test.testCollisionDetectionRule();
            System.out.println("testCollisionDetectionRule PASSED");
        } catch (AssertionError e) {
            System.out.println("testCollisionDetectionRule FAILED: " + e.getMessage());
        }
        
        System.out.println("All tests completed.");
    }
}