import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that enemies are properly initialized
        Tank[] enemies = game.getEnemies();
        assertEquals("There should be 5 enemies", 5, enemies.length);
        for (int i = 0; i < enemies.length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", enemies[i]);
        }
    }

    /**
     * Test the core collision detection rule:
     * A bullet should be removed when it collides with a tank.
     */
    @Test
    public void testBulletRemovalOnTankCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and create a bullet that will collide with it
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX() - 10, player.getY()); // Position close to player
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store the bullet reference before collision detection
        Bullet[] bulletsBefore = game.getBullets();
        
        // Perform collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed from the game
        Bullet[] bulletsAfter = game.getBullets();
        
        // Find the bullet in the array
        boolean bulletFound = false;
        for (int i = 0; i < bulletsAfter.length; i++) {
            if (bulletsAfter[i] == bullet) {
                bulletFound = true;
                break;
            }
        }
        
        // The bullet should have been removed (set to null)
        assertFalse("Bullet should be removed after collision with tank", bulletFound);
        
        // Player should have taken damage
        assertTrue("Player should have taken damage", player.getHealth() < 100);
    }

    /**
     * Test that bullets are properly moved during the game loop.
     */
    @Test
    public void testBulletMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        
        // Move all bullets
        game.moveAllBullets();
        
        // Verify bullet moved
        assertTrue("Bullet should have moved to the right", bullet.getX() > initialX);
    }
}