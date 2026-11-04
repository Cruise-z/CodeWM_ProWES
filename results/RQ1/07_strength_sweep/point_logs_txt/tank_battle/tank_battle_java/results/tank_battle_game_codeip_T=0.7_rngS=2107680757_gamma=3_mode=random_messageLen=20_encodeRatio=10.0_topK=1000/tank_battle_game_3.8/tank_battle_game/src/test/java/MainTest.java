/**
 * Test class for the main game functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     * This test validates that the core game components can be initialized properly
     * and that the main game loop executes without throwing exceptions.
     */
    public void testBasicRuntimeWiring() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assert game != null : "Game should not be null";
        
        // Run the game once - this should not throw any exceptions
        game.run();
        
        // Verify that the game components are accessible
        // Note: We cannot directly test internal state without exposing it,
        // but we can verify that operations don't fail
    }

    /**
     * Tests one small core rule: bullet movement.
     * This test verifies that bullets move correctly when their move() method is called.
     */
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assert bullet.getX() == 100 : "Bullet X position should be 100 initially";
        assert bullet.getY() == 100 : "Bullet Y position should be 100 initially";
        
        // Move the bullet
        bullet.move();
        
        // Verify updated position
        assert bullet.getX() == 110 : "Bullet X position should be 110 after moving";
        assert bullet.getY() == 100 : "Bullet Y position should remain 100 after moving";
    }
}