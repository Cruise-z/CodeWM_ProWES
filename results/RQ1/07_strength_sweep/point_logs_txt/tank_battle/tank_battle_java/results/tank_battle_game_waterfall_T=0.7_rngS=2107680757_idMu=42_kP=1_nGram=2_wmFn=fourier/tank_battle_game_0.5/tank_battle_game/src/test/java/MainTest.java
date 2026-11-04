import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial bullets array is empty
        assertEquals("Initial bullets array should be empty", 0, game.getBullets().length);
    }
    
    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when the update method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial position
        int initialX = player.getX();
        int initialY = player.getY();
        
        // Call update to move the tank
        game.update();
        
        // Verify the tank moved
        assertEquals("Player tank should have moved 10 units to the right", initialX + 10, player.getX());
        assertEquals("Player tank Y position should remain unchanged", initialY, player.getY());
        
        // Move enemy tanks
        Tank[] enemies = game.getEnemies();
        for (Tank enemy : enemies) {
            if (enemy != null) {
                int enemyInitialX = enemy.getX();
                game.update();
                assertEquals("Enemy tank should have moved 10 units to the right", enemyInitialX + 10, enemy.getX());
            }
        }
    }
    
    /**
     * Tests bullet creation and movement.
     * Verifies that tanks can fire bullets and bullets move correctly.
     */
    @Test
    public void testBulletFiringAndMovement() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Store initial bullet count
        int initialBulletCount = game.getBullets().length;
        
        // Player fires a bullet
        Bullet bullet = player.fire();
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Bullet count should increase by 1", initialBulletCount + 1, game.getBullets().length);
        
        // Store initial bullet position
        int initialBulletX = bullet.getX();
        int initialBulletY = bullet.getY();
        
        // Update game to move bullet
        game.update();
        
        // Verify bullet moved
        assertEquals("Bullet should have moved 15 units to the right", initialBulletX + 15, bullet.getX());
        assertEquals("Bullet Y position should remain unchanged", initialBulletY, bullet.getY());
    }
}