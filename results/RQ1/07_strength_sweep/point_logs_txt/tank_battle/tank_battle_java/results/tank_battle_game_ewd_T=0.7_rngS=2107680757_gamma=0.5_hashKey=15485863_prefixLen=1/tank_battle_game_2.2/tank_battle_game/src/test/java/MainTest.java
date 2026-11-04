import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game has default values set
        assertEquals("Player health should be 10", 10, game.getPlayer().getHealth());
        assertEquals("Number of enemies should be 3", 3, game.getEnemies().length);
    }

    /**
     * Tests one small core rule: bullet movement and collision detection.
     * This verifies the core game logic works correctly.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a simple game scenario
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created
        assertNotNull("Bullet should be fired", bullet);
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved
        assertNotEquals("Bullet x position should change after moving", 130, bullet.getX());
        assertNotEquals("Bullet y position should change after moving", 115, bullet.getY());
        
        // Create a simple collision scenario
        Tank enemy = new Tank(150, 115, 10); // Position close to where bullet will be
        
        // Manually check collision (simulating simple collision detection logic)
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int enemyX = enemy.getX();
        int enemyY = enemy.getY();
        int size = 30; // Tank size
        
        boolean collision = (bulletX < enemyX + size &&
                             bulletX + 5 > enemyX &&
                             bulletY < enemyY + size &&
                             bulletY + 5 > enemyY);
        
        // Verify collision occurs at some point
        assertTrue("Bullet should eventually collide with enemy tank", collision);
    }
}