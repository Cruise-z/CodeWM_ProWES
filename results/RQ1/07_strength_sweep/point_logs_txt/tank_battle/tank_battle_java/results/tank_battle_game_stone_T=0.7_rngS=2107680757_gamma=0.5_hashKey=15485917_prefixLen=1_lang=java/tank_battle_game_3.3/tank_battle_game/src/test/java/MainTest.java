import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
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
        assertEquals("Player tank should start with 100 health", 100, game.getPlayer().getHealth());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify initial state of enemies
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
    }

    /**
     * Test one small core rule: collision detection between bullet and tank.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a simple scenario for collision test
        Game game = new Game();
        
        // Create a bullet near an enemy tank
        Tank enemy = game.getEnemies()[0];
        Bullet bullet = new Bullet(enemy.getX() - 25, enemy.getY(), 0); // Bullet 25 pixels left of enemy
        
        // Add bullet to game bullets array
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length + 1];
        System.arraycopy(oldBullets, 0, newBullets, 0, oldBullets.length);
        newBullets[oldBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Run collision detection
        game.detectCollisions();
        
        // Verify that the collision occurred (enemy health reduced)
        assertTrue("Enemy health should be reduced due to collision", enemy.getHealth() < 100);
        
        // Verify that bullet was deactivated
        assertFalse("Bullet should be deactivated after collision", bullet.isActive());
    }
}