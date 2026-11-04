import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Test that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial player position
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        // Verify initial enemy positions
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemies", 3, enemies.length);
        assertEquals("Enemy 0 should start at x=200", 200, enemies[0].getX());
        assertEquals("Enemy 1 should start at x=300", 300, enemies[1].getX());
        assertEquals("Enemy 2 should start at x=400", 400, enemies[2].getX());
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when the move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank should start at x=100", 100, tank.getX());
        assertEquals("Tank should start at y=100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify position after movement
        assertEquals("Tank should move to x=101 after one move", 101, tank.getX());
        assertEquals("Tank y position should remain unchanged", 100, tank.getY());
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when the move() method is called.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Verify initial position
        assertEquals("Bullet should start at x=100", 100, bullet.getX());
        assertEquals("Bullet should start at y=100", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify position after movement
        assertEquals("Bullet should move to x=101 after one move", 101, bullet.getX());
        assertEquals("Bullet y position should remain unchanged", 100, bullet.getY());
    }

    /**
     * Tests a small core rule: collision detection between bullet and tank.
     * Verifies that when a bullet hits a tank, the tank's health decreases.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Verify initial health
        assertEquals("Player should start with 100 health", 100, player.getHealth());
        
        // Create a bullet that will collide with the player tank
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
        
        // Simulate collision detection
        CollisionDetector collisionDetector = game.getCollisionDetector();
        collisionDetector.detectCollisions(game);
        
        // Verify that bullet was removed
        assertEquals("Bullet should be removed after collision", 0, game.getBullets().length);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease by 10", 90, player.getHealth());
    }
}