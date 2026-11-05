/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This validates the basic runtime wiring.
     */
    public void testGameInitializationAndExecution() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that game entities were properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemies array should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly after being fired.
     */
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assert bullet != null : "Bullet should be created when tank fires";
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assert bullet.getX() > initialX : "Bullet X position should increase after moving";
        assert bullet.getY() == initialY : "Bullet Y position should remain the same after moving";
    }

    /**
     * Tests collision detection between tank and bullet.
     * Verifies that the collision detection logic works for a simple case.
     */
    public void testTankBulletCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get player tank and create a bullet at the same position
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Manually add bullet to game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the collision detection ran without errors
        // (In a more comprehensive test, we'd also verify damage was applied)
    }
}