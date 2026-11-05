import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertEquals("There should be 3 enemies", 3, enemies.length);
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", enemies[i]);
        }
        
        // Verify that bullets array is empty initially
        Bullet[] bullets = game.getBullets();
        assertNotNull("Bullets array should not be null", bullets);
        assertEquals("Bullets array should be empty initially", 0, bullets.length);
    }

    /**
     * Tests a small core rule: tank movement.
     * This verifies that tanks can move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals("Tank X position should increase by speed", 
                    initialX + Tank.SPEED, tank.getX());
        assertEquals("Tank Y position should remain the same", 
                    initialY, tank.getY());
    }

    /**
     * Tests bullet creation and movement.
     * This verifies that bullets are created and move correctly.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a tank
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be created when tank fires", bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals("Bullet X position should increase by speed", 
                    initialX + Bullet.SPEED, bullet.getX());
        assertEquals("Bullet Y position should remain the same", 
                    initialY, bullet.getY());
    }

    /**
     * Tests collision detection between bullet and tank.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game
        Game game = new Game();
        
        // Create a tank and a bullet at positions that will collide
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Position where collision should occur
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Manually set the player tank to the test tank
        // This is a workaround to avoid complex setup
        Tank originalPlayer = game.getPlayer();
        game.getClass().getDeclaredFields()[0].setAccessible(true);
        try {
            game.getClass().getDeclaredField("player").set(game, tank);
        } catch (Exception e) {
            // Ignore exception for this test
        }
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the tank took damage
        assertTrue("Tank should take damage from bullet", tank.getHealth() < 100);
        
        // Restore original player
        try {
            game.getClass().getDeclaredField("player").set(game, originalPlayer);
        } catch (Exception e) {
            // Ignore exception for this test
        }
    }
}