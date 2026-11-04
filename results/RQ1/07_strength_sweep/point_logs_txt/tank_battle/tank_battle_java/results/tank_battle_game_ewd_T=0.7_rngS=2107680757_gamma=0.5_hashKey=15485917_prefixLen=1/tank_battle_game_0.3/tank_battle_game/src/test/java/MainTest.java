import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are initialized
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy " + i + " should start at correct x position", 200 + i * 100, game.getEnemies()[i].getX());
            assertEquals("Enemy " + i + " should start at y=200", 200, game.getEnemies()[i].getY());
        }
        
        // Verify map dimensions
        assertEquals("Map width should be 800", 800, game.getMap().getWidth());
        assertEquals("Map height should be 600", 600, game.getMap().getHeight());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies the core collision logic works correctly.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create necessary components
        Map map = new Map(800, 600);
        ScoreBoard scoreBoard = new ScoreBoard();
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a player tank at position (100, 100)
        Tank player = new Tank(100, 100);
        
        // Create an enemy tank at position (120, 120) - close enough to collide
        Tank enemy = new Tank(120, 120);
        
        // Create a bullet at position (110, 110) - should collide with enemy
        Bullet bullet = new Bullet(110, 110);
        
        // Create bullet array
        Bullet[] bullets = {bullet};
        
        // Create enemy array
        Tank[] enemies = {enemy};
        
        // Store initial health values
        int initialPlayerHealth = player.getHealth();
        int initialEnemyHealth = enemy.getHealth();
        int initialScore = scoreBoard.getScore();
        
        // Perform collision detection
        collisionDetector.detectCollisions(bullets, enemies, player, scoreBoard);
        
        // Verify collision results
        assertEquals("Player health should remain unchanged (no collision with bullet)", 
                     initialPlayerHealth, player.getHealth());
        assertEquals("Enemy health should decrease by 10 due to collision", 
                     initialEnemyHealth - 10, enemy.getHealth());
        assertEquals("Score should increase by 10 for hitting enemy", 
                     initialScore + 10, scoreBoard.getScore());
    }

    /**
     * Tests that the main entry point can be called without issues.
     * This ensures the runtime bootstrap works correctly.
     */
    @Test
    public void testMainEntryPoint() {
        // This test mainly ensures that Main.main() can be called
        // without throwing exceptions. Since it's a simple bootstrap,
        // we just verify it doesn't crash.
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main() should not throw exceptions: " + e.getMessage());
        }
    }
}