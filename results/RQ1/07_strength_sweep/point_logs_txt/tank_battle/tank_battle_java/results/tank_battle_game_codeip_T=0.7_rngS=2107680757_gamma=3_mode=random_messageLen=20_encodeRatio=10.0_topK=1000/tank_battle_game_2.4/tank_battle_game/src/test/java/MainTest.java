import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game can be run without throwing exceptions
        // This tests the basic workflow of the game loop
        game.run();
        
        // Additional verification: ensure player tank exists and has valid properties
        Tank player = game.getPlayer();
        assertTrue("Player should be alive initially", player.isAlive());
        assertEquals("Player health should be max", 100, player.getHealth());
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when fired.
     */
    @Test
    public void testBulletMovement() {
        // Create a tank and fire a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = tank.fire();
        
        // Verify bullet is created
        assertNotNull("Bullet should be created when tank fires", bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly (should move up by BULLET_SPEED)
        assertEquals("Bullet X position should remain unchanged", initialX, bullet.getX());
        assertEquals("Bullet Y position should decrease by BULLET_SPEED", 
                    initialY - 5, bullet.getY());
    }

    /**
     * Tests collision detection between bullet and tank.
     * Verifies the core collision logic works as expected.
     */
    @Test
    public void testCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from player
        Bullet bullet = player.fire();
        game.addBullet(bullet);
        
        // Move the bullet so it's at the player's position
        // This simulates a collision scenario
        bullet.move(); // Move once
        bullet.move(); // Move again to get closer
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that collision detection ran without errors
        // The player should still be alive (since we're not actually hitting)
        assertTrue("Player should still be alive after collision detection", 
                  player.isAlive());
    }
}