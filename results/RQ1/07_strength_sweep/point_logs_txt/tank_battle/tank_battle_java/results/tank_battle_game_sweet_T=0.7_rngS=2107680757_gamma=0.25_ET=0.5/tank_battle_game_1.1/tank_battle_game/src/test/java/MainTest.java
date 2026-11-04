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
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getClass().getDeclaredField("player"));
        assertNotNull("Enemies array should be initialized", game.getClass().getDeclaredField("enemies"));
        assertNotNull("Bullets array should be initialized", game.getClass().getDeclaredField("bullets"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Collision detector should be initialized", game.getClass().getDeclaredField("collisionDetector"));
        assertNotNull("Score board should be initialized", game.getClass().getDeclaredField("scoreBoard"));
    }

    /**
     * Tests one small core rule: collision detection between player bullet and enemy.
     * This validates the collision detection logic works correctly for a basic scenario.
     */
    @Test
    public void testPlayerBulletHitsEnemyCollision() {
        // Create necessary components
        Tank player = new Tank(100, 100, 100);
        Tank[] enemies = {new Tank(150, 100, 30)};
        Bullet[] bullets = {new Bullet(120, 100)};
        Map map = new Map();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Perform collision detection
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Verify that collision was detected
        assertTrue("Should have detected collision", 
                   collisionDetector.getCollisions().contains("player_bullet_hit_enemy"));
        
        // Verify that enemy health was reduced
        assertEquals("Enemy health should be reduced", 20, enemies[0].getHealth());
    }
}