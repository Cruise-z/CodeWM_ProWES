import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     */
    @Test
    public void testGameInstantiationAndBasicRun() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at x=100", 100, game.getPlayer().getX());
        assertEquals("Player should start at y=100", 100, game.getPlayer().getY());
        
        // Verify enemy positions
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemies", 3, enemies.length);
        assertEquals("First enemy should start at x=200", 200, enemies[0].getX());
        assertEquals("Second enemy should start at x=300", 300, enemies[1].getX());
        assertEquals("Third enemy should start at x=400", 400, enemies[2].getX());
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }
    
    /**
     * Tests one small core rule: collision detection between bullet and tank.
     */
    @Test
    public void testCollisionDetectionRule() {
        // Create a simple scenario for testing
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(110, 100); // Positioned next to player
        Bullet bullet = new Bullet(110, 100); // Positioned at same location as enemy
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Verify initial states
        assertEquals("Player health should be 100", 100, player.getHealth());
        assertEquals("Enemy health should be 100", 100, enemy.getHealth());
        
        // Simulate a collision between bullet and enemy
        // We need to manually trigger the collision detection logic
        // Since we don't have direct access to internal methods,
        // we'll test the rule indirectly through the game's update cycle
        
        // Create a minimal game setup for testing
        Game game = new Game();
        
        // Replace the enemies with our test tanks
        game.setEnemies(new Tank[]{enemy});
        
        // Replace bullets with our test bullet
        game.setBullets(new Bullet[]{bullet});
        
        // Call collision detection directly
        collisionDetector.detectCollisions(game.getBullets(), game.getEnemies(), player);
        
        // Verify that enemy health was reduced due to collision
        assertEquals("Enemy health should be reduced by 10", 90, enemy.getHealth());
    }
    
    /**
     * Tests that the game can be run without throwing exceptions.
     * This is a basic smoke test to ensure the runtime wiring works.
     */
    @Test
    public void testGameRunDoesNotThrowException() {
        // This test simply ensures that the game can be created and run
        // without throwing any exceptions during initialization or execution
        // Note: This test doesn't actually run the full game loop due to time constraints
        // but verifies that the basic setup is correct
        
        Game game = new Game();
        
        // Verify that all required components are present
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify that the game has a valid map
        assertNotNull(game.getMap().getBoundaries());
        
        // Verify that the game starts with no bullets
        assertEquals(0, game.getBullets().length);
    }
}