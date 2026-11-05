/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game != null : "Game should be initialized";
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests a small core rule: bullet movement.
     * This verifies that bullets move correctly when updated.
     */
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assert bullet.getX() == 100 : "Bullet X position should be 100 initially";
        assert bullet.getY() == 100 : "Bullet Y position should be 100 initially";
        
        // Move the bullet
        bullet.move();
        
        // Verify new position after movement
        assert bullet.getX() == 115 : "Bullet X position should be 115 after moving";
        assert bullet.getY() == 100 : "Bullet Y position should remain 100 after moving";
    }

    /**
     * Tests a small core rule: tank movement.
     * This verifies that tanks move correctly when updated.
     */
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assert tank.getX() == 100 : "Tank X position should be 100 initially";
        assert tank.getY() == 100 : "Tank Y position should be 100 initially";
        
        // Move the tank
        tank.move();
        
        // Verify new position after movement
        assert tank.getX() == 110 : "Tank X position should be 110 after moving";
        assert tank.getY() == 100 : "Tank Y position should remain 100 after moving";
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * This verifies that collision detection works for simple cases.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (110, 100) - close enough to collide
        Tank tank = new Tank(110, 100);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually set the player tank
        game.setPlayer(tank);
        
        // Get the collision detector
        CollisionDetector cd = game.getCollisionDetector();
        
        // Call collision detection
        cd.detectCollisions(game);
        
        // Verify that the tank's health was reduced (collision occurred)
        assert tank.getHealth() == 90 : "Tank health should be reduced by 10 due to collision";
    }
}