/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game.
     * Ensures that the main entry point can create and run a game instance.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assert game.getPlayer() != null : "Player tank should be initialized";
        assert game.getEnemies() != null : "Enemy tanks should be initialized";
        assert game.getBullets() != null : "Bullets array should be initialized";
        assert game.getMap() != null : "Map should be initialized";
        assert game.getCollisionDetector() != null : "Collision detector should be initialized";
        assert game.getScoreBoard() != null : "Score board should be initialized";
        
        // Verify that enemies are properly created
        assert game.getEnemies().length == 3 : "Should have 3 enemy tanks";
        for (Tank enemy : game.getEnemies()) {
            assert enemy != null : "Each enemy tank should be initialized";
        }
    }

    /**
     * Tests one small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
     */
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved correctly (should move up by 10 units)
        assert bullet.getX() == initialX : "Bullet X position should remain unchanged";
        assert bullet.getY() == initialY - 10 : "Bullet Y position should decrease by 10";
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    public void testTankMovement() {
        // Create a tank at position (50, 50)
        Tank tank = new Tank(50, 50);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank moved correctly (should move right by 5 units)
        assert tank.getX() == initialX + 5 : "Tank X position should increase by 5";
        assert tank.getY() == initialY : "Tank Y position should remain unchanged";
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * Verifies that collision detection works for a simple case.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to game
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length + 1];
        System.arraycopy(oldBullets, 0, newBullets, 0, oldBullets.length);
        newBullets[oldBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Store initial player health
        int initialPlayerHealth = game.getPlayer().getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health was reduced
        assert game.getPlayer().getHealth() == initialPlayerHealth - 10 : 
            "Player health should decrease by 10 due to collision";
        
        // Verify that bullet was removed
        assert game.getBullets().length == oldBullets.length : 
            "Bullet should be removed after collision";
    }

    /**
     * Tests the boundary checking functionality.
     * Ensures that bullets outside map boundaries are correctly identified.
     */
    public void testBoundaryChecking() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet that is out of bounds (below the map)
        Bullet bullet = new Bullet(100, 700); // Beyond the map height of 600
        
        // Check if bullet is within bounds
        boolean withinBounds = game.isWithinBounds(bullet);
        
        // Verify that bullet is detected as out of bounds
        assert !withinBounds : "Bullet should be detected as out of bounds";
    }
}