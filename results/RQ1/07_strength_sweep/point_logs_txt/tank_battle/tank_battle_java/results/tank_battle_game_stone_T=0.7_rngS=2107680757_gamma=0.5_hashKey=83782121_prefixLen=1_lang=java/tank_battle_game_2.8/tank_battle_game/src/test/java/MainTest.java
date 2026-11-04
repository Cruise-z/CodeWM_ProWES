import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull(game.getPlayer(), "Player tank should not be null");
        assertNotNull(game.getEnemies(), "Enemies array should not be null");
        assertNotNull(game.getMap(), "Map should not be null");
        assertNotNull(game.getCollisionDetector(), "Collision detector should not be null");
        assertNotNull(game.getScoreBoard(), "Score board should not be null");
        
        // Verify initial state
        assertEquals(100, game.getPlayer().getHealth(), "Player health should start at 100");
        assertEquals(2, game.getEnemies().length, "Should have 2 enemies");
        assertArrayEquals(new Tank[]{new Tank(500, 500), new Tank(300, 200)}, 
                         game.getEnemies(), "Enemies should be initialized at correct positions");
        
        // Verify that the game can be run without throwing exceptions
        assertDoesNotThrow(() -> game.run(), "Game run should not throw exceptions");
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the collision detection functionality works as expected.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Fire a bullet from player
        Bullet playerBullet = game.getPlayer().fire();
        assertNotNull(playerBullet, "Player should be able to fire a bullet");
        
        // Add the bullet to the game's bullet array
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = playerBullet;
        // Since bullets is private, we need to directly access it through reflection or
        // we simulate by manually testing the collision logic
        
        // Manually test collision detection
        Tank[] enemies = game.getEnemies();
        Tank enemy = enemies[0]; // Take the first enemy
        
        // Create a bullet that should collide with the enemy tank
        Bullet collidingBullet = new Bullet(enemy.getX(), enemy.getY());
        
        // Use CollisionDetector to test the collision
        CollisionDetector detector = game.getCollisionDetector();
        // Since we cannot directly call detectCollisions without modifying the game state,
        // we test the collision logic directly
        assertTrue(detector.isColliding(collidingBullet, enemy), 
                  "Bullet should collide with tank at same position");
        
        // Create a bullet that should not collide with the enemy tank
        Bullet nonCollidingBullet = new Bullet(enemy.getX() + 100, enemy.getY() + 100);
        assertFalse(detector.isColliding(nonCollidingBullet, enemy), 
                   "Bullet should not collide with tank at far position");
    }
}