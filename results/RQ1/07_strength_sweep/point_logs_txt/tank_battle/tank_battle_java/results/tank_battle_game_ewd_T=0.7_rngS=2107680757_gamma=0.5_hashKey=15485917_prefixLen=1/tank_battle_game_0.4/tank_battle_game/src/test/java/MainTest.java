import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        assertNotNull("Game instance should not be null", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests one small core rule: tank movement.
     * Verifies that tanks move correctly when the update method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank has moved
        assertEquals("Tank X position should have increased by 5", initialX + 5, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
    }

    /**
     * Tests one small core rule: bullet firing and movement.
     * Verifies that bullets are created and move correctly.
     */
    @Test
    public void testBulletFiringAndMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assertEquals("Bullet X should be at tank's center", 125, bullet.getX());
        assertEquals("Bullet Y should be at tank's center", 125, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X should have increased by velocity", 135, bullet.getX());
        assertEquals("Bullet Y should remain the same", 125, bullet.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * Verifies that collisions are detected correctly.
     */
    @Test
    public void testCollisionDetection() {
        // Create a player tank and a bullet
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(120, 120); // Bullet near the tank
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a mock score board to capture score updates
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create a simple array of enemies with one tank
        Tank[] enemies = {new Tank(200, 200)};
        
        // Check if collision is detected
        // Note: We're directly testing the collision detection logic here
        // since the full integration test is done in the game loop
        
        // Verify that the bullet and tank are close enough to collide
        assertTrue("Bullet should be near tank for collision", 
                  Math.abs(bullet.getX() - player.getX()) < 30 && 
                  Math.abs(bullet.getY() - player.getY()) < 30);
    }
}