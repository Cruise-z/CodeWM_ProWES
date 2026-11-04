import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that the game was initialized correctly
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Test core rule: bullet movement.
     * Verifies that bullets move correctly when fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move("up");
        
        // Verify bullet moved correctly
        assertEquals(originalX, bullet.getX());
        assertEquals(originalY - 5, bullet.getY());
    }

    /**
     * Test core rule: tank movement.
     * Verifies that tanks move correctly in different directions.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move tank up
        tank.move("up");
        assertEquals(originalX, tank.getX());
        assertEquals(originalY - 10, tank.getY());
        
        // Move tank down
        tank.move("down");
        assertEquals(originalX, tank.getX());
        assertEquals(originalY, tank.getY());
        
        // Move tank left
        tank.move("left");
        assertEquals(originalX - 10, tank.getX());
        assertEquals(originalY, tank.getY());
        
        // Move tank right
        tank.move("right");
        assertEquals(originalX, tank.getX());
        assertEquals(originalY, tank.getY());
    }

    /**
     * Test core rule: collision detection.
     * Verifies that collision detection works for bullet-tank interactions.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        int initialPlayerHealth = player.getHealth();
        
        // Create a bullet at the same position as the player
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the player health decreased
        assertTrue(player.getHealth() < initialPlayerHealth);
    }
}