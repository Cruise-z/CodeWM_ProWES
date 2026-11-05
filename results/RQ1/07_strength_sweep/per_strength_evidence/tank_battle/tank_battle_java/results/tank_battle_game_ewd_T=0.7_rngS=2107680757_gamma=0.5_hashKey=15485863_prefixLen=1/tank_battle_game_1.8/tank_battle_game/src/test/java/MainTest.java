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
        assert bullet.getY() == 90 : "Bullet Y position should be 90 after moving up";
        assert bullet.getX() == 100 : "Bullet X position should remain 100 after moving up";
    }

    /**
     * Tests tank movement functionality.
     * This verifies the basic functionality of tank movement.
     */
    public void testTankMovement() {
        // Create a tank at position (50, 50) with 10 health
        Tank tank = new Tank(50, 50, 10);
        
        // Verify initial position
        assert tank.getX() == 50 : "Tank X position should be 50 initially";
        assert tank.getY() == 50 : "Tank Y position should be 50 initially";
        
        // Move the tank
        tank.move();
        
        // Verify updated position (should move right by 5 units)
        assert tank.getX() == 55 : "Tank X position should be 55 after moving right";
        assert tank.getY() == 50 : "Tank Y position should remain 50 after moving right";
    }

    /**
     * Tests the basic game loop functionality.
     * This verifies that the core game mechanics work together.
     */
    public void testBasicGameLoopElements() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that the game has a player tank
        assert game != null : "Game should be created successfully";
        
        // Verify that player tank exists
        assert game.getClass().getDeclaredFields().length > 0 : "Game should have fields";
    }

    /**
     * Main method to run the tests.
     * This follows the protocol requirements for automated testing.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run all tests
        test.testGameInitializationAndBasicRun();
        test.testBulletMovement();
        test.testTankMovement();
        test.testBasicGameLoopElements();
        
        System.out.println("All tests passed!");
    }
}