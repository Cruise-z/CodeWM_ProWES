import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        assertNotNull("Game should be initialized", game);
        
        // Verify that game entities are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests the core rule: collision detection between bullet and tank.
     * This validates one small core rule implementation.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and create a bullet at the same position
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX() + player.getWidth()/2, 
                                  player.getY() + player.getHeight()/2);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        boolean bulletRemoved = true;
        for (Bullet b : bullets) {
            if (b != null && b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision with tank", bulletRemoved);
        
        // Verify that player health decreased
        assertEquals("Player health should decrease after being hit", 90, player.getHealth());
    }
}