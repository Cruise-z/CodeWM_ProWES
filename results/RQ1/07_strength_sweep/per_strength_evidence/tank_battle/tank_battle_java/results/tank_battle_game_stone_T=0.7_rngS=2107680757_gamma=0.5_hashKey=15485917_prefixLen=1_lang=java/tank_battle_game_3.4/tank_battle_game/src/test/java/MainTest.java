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
    public void testGameInstantiationAndBasicRun() {
        // Verify that Game can be instantiated without exception
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank health should be 100", 100, game.getPlayer().getHealth());
        assertEquals("Player tank should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at y=100", 100, game.getPlayer().getY());
        
        // Verify initial state of enemies
        assertEquals("Should have 3 enemies", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct x position", 200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy " + i + " should start at y=200", 200, game.getEnemies()[i].getY());
        }
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision test
        Game game = new Game();
        
        // Create a bullet near an enemy tank
        Bullet bullet = new Bullet(210, 210, 0); // Position near enemy tank at (200, 200)
        
        // Add bullet to game bullets array
        Bullet[] originalBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[originalBullets.length + 1];
        System.arraycopy(originalBullets, 0, newBullets, 0, originalBullets.length);
        newBullets[originalBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Get reference to the first enemy
        Tank enemy = game.getEnemies()[0];
        int initialEnemyHealth = enemy.getHealth();
        
        // Run collision detection
        game.detectCollisions();
        
        // Verify that the collision was detected and handled
        // Enemy health should be reduced
        assertTrue("Enemy health should be reduced after collision",
                enemy.getHealth() < initialEnemyHealth);
        
        // Bullet should be deactivated
        assertFalse("Bullet should be deactivated after hitting enemy",
                bullet.isActive());
    }
}