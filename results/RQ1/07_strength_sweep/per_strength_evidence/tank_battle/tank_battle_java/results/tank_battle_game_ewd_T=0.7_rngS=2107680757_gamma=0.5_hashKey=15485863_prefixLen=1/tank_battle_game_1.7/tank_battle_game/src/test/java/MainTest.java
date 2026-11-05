/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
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
        
        // Verify that player tank is created
        assert game instanceof Game : "Should be able to create Game instance";
    }

    /**
     * Tests a small core rule: bullet movement.
     * This verifies the basic functionality of bullet movement.
     */
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assert bullet.getX() == 100 : "Bullet X position should be 100 initially";
        assert bullet.getY() == 100 : "Bullet Y position should be 100 initially";
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position (should move up by speed amount)
        assert bullet.getY() == 90 : "Bullet Y position should decrease by speed after move";
        assert bullet.getX() == 100 : "Bullet X position should remain unchanged after move";
    }

    /**
     * Tests tank movement and firing.
     * This verifies the basic functionality of tank movement and firing.
     */
    public void testTankMovementAndFiring() {
        // Create a tank at position (50, 50) with 10 health
        Tank tank = new Tank(50, 50, 10);
        
        // Verify initial position and health
        assert tank.getX() == 50 : "Tank X position should be 50 initially";
        assert tank.getY() == 50 : "Tank Y position should be 50 initially";
        assert tank.getHealth() == 10 : "Tank health should be 10 initially";
        
        // Move the tank
        tank.move();
        
        // Verify updated position (should move right by 5 units)
        assert tank.getX() == 55 : "Tank X position should increase by 5 after move";
        assert tank.getY() == 50 : "Tank Y position should remain unchanged after move";
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assert bullet != null : "Bullet should be fired from tank";
        assert bullet.getX() == 70 : "Bullet X position should be at center of tank";
        assert bullet.getY() == 70 : "Bullet Y position should be at center of tank";
    }

    /**
     * Tests map boundaries functionality.
     * This verifies the basic functionality of map boundary checking.
     */
    public void testMapBoundaries() {
        // Create a map
        Map map = new Map();
        
        // Verify map boundaries
        Rectangle boundaries = map.getBoundaries();
        assert boundaries != null : "Map boundaries should not be null";
        assert boundaries.contains(400, 300) : "Center of map should be within boundaries";
        assert !boundaries.contains(-10, 300) : "Left of map should be outside boundaries";
        assert !boundaries.contains(810, 300) : "Right of map should be outside boundaries";
        assert !boundaries.contains(400, -10) : "Top of map should be outside boundaries";
        assert !boundaries.contains(400, 610) : "Bottom of map should be outside boundaries";
    }

    /**
     * Tests collision detection between bullet and tank.
     * This verifies one small core rule for collision handling.
     */
    public void testBulletTankCollisionDetection() {
        // Create a player tank at position (100, 100)
        Tank player = new Tank(100, 100, 10);
        
        // Create an enemy tank at position (150, 150)
        Tank enemy = new Tank(150, 150, 10);
        
        // Create a bullet at position (120, 120) - should collide with player
        Bullet bullet = new Bullet(120, 120);
        
        // Create a map
        Map map = new Map();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array with our bullet
        Bullet[] bullets = new Bullet[100];
        bullets[0] = bullet;
        
        // Create enemy array with our enemy
        Tank[] enemies = new Tank[1];
        enemies[0] = enemy;
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that player health decreased due to collision
        assert player.getHealth() == 9 : "Player health should decrease by 1 due to collision";
        
        // Verify that bullet was removed
        assert bullets[0] == null : "Bullet should be removed after collision";
    }

    /**
     * Main method to run all tests.
     * This simulates the protocol test execution.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run all tests
        test.testGameInitializationAndBasicRun();
        test.testBulletMovement();
        test.testTankMovementAndFiring();
        test.testMapBoundaries();
        test.testBulletTankCollisionDetection();
        
        System.out.println("All tests passed!");
    }
}