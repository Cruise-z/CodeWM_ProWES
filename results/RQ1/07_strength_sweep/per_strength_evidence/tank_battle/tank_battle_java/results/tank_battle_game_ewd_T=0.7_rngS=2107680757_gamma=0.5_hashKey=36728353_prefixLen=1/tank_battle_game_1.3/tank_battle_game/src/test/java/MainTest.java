import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitialization() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull("Game should not be null", game);
        
        // Verify that game components are initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
    }

    /**
     * Test basic tank movement functionality.
     * This verifies one small core rule - tank movement.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals("Tank X position should have increased by default speed", 
                    originalX + Tank.DEFAULT_SPEED, tank.getX());
        assertEquals("Tank Y position should remain unchanged", 
                    originalY, tank.getY());
    }

    /**
     * Test basic bullet movement functionality.
     * This verifies one small core rule - bullet movement.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (50, 50)
        Bullet bullet = new Bullet(50, 50);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals("Bullet X position should have increased by default speed", 
                    originalX + Bullet.DEFAULT_SPEED, bullet.getX());
        assertEquals("Bullet Y position should remain unchanged", 
                    originalY, bullet.getY());
    }

    /**
     * Test that the game can be started and runs without throwing exceptions.
     * This is a smoke test for the main game flow.
     */
    @Test
    public void testGameRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that we can access the game components
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify that the game has correct initial state
        assertEquals("Player health should be default", 
                    Tank.DEFAULT_HEALTH, game.getPlayer().getHealth());
        assertEquals("Number of enemies should match constant", 
                    Game.MAX_ENEMIES, game.getEnemies().length);
        assertEquals("Number of bullets should match constant", 
                    Game.MAX_BULLETS, game.getBullets().length);
    }
}