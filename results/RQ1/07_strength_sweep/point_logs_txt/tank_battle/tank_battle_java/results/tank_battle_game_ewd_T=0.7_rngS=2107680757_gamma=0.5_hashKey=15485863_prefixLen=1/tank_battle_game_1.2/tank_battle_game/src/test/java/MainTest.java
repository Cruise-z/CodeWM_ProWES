/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game.
     * Ensures that the main entry point can create and run a game instance.
     */
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was initialized correctly
        assert game != null : "Game should be initialized";
        
        // Verify that game entities are properly created
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when moved.
     */
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved upward (negative Y direction)
        assert bullet.getY() < initialY : "Bullet should move upward";
        assert bullet.getY() == initialY - 10 : "Bullet should move by its speed (10)";
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when moved.
     */
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved diagonally (both X and Y increase)
        assert tank.getX() > initialX : "Tank should move right";
        assert tank.getY() > initialY : "Tank should move down";
        assert tank.getX() == initialX + 5 : "Tank should move by 5 units in X direction";
        assert tank.getY() == initialY + 5 : "Tank should move by 5 units in Y direction";
    }

    /**
     * Tests one small core rule: collision detection between tank and bullet.
     * Verifies that collision detection works for a simple case.
     */
    public void testTankBulletCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial health
        int initialHealth = player.getHealth();
        
        // Manually trigger collision detection
        CollisionDetector detector = game.getCollisionDetector();
        detector.detectCollisions(game);
        
        // Verify that player health decreased due to collision
        assert player.getHealth() < initialHealth : "Player health should decrease after collision";
        assert player.getHealth() == initialHealth - 10 : "Player health should decrease by 10";
        
        // Verify that the bullet was removed from the game
        Bullet[] bullets = game.getBullets();
        assert bullets.length == 0 : "Bullet should be removed after collision";
    }

    /**
     * Runs all tests in this class.
     */
    public static void main(String[] args) {
        MainTest test = new MainTest();
        
        // Run individual tests
        test.testGameInitialization();
        test.testBulletMovement();
        test.testTankMovement();
        test.testTankBulletCollision();
        
        System.out.println("All tests passed!");
    }
}