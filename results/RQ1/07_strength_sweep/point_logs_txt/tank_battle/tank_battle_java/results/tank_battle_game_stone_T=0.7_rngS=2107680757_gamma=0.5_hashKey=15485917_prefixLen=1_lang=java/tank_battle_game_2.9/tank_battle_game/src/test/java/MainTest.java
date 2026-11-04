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
        // Verify that Game can be instantiated without exceptions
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
            assertEquals("Enemy " + i + " should start at correct position", 200, game.getEnemies()[i].getY());
        }
        
        // Verify initial state of bullets array
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Should start with 0 bullets", 0, game.getBullets().length);
        
        // Verify map initialization
        assertNotNull("Map boundaries should be retrievable", game.getMap().getBoundaries());
        
        // Verify score board initialization
        assertEquals("Score should start at 0", 0, game.getScoreBoard().getScore());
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
        Tank enemy = game.getEnemies()[0];
        Bullet bullet = new Bullet(enemy.getX() - 25, enemy.getY(), 0); // Bullet 25 pixels left of enemy
        
        // Add the bullet to the game
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length + 1];
        System.arraycopy(oldBullets, 0, newBullets, 0, oldBullets.length);
        newBullets[oldBullets.length] = bullet;
        game.setBullets(newBullets);
        
        // Before collision, enemy should have full health
        int initialEnemyHealth = enemy.getHealth();
        assertTrue("Enemy should have full health before collision", initialEnemyHealth > 0);
        
        // Run collision detection
        game.detectCollisions();
        
        // After collision, enemy health should be reduced
        int newEnemyHealth = enemy.getHealth();
        assertTrue("Enemy health should be reduced after collision", newEnemyHealth < initialEnemyHealth);
        
        // Bullet should be removed
        boolean bulletRemoved = true;
        for (Bullet b : game.getBullets()) {
            if (b == bullet) {
                bulletRemoved = false;
                break;
            }
        }
        assertTrue("Bullet should be removed after collision", bulletRemoved);
    }
}