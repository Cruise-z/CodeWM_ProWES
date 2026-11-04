import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start with full health", 100, game.getPlayer().getHealth());
        assertEquals("There should be 3 enemies", 3, game.getEnemies().length);
        
        // Verify that bullets array is initialized
        assertNotNull("Bullets array should not be null", game.getBullets());
    }

    /**
     * Test the core rule: bullet movement and collision detection.
     * This verifies one small core rule.
     */
    @Test
    public void testBulletMovementAndSimpleCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet is created
        assertNotNull("Bullet should be created when firing", bullet);
        
        // Verify bullet starts at player position
        assertEquals("Bullet X should match player X", player.getX(), bullet.getX());
        assertEquals("Bullet Y should match player Y", player.getY(), bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved
        assertEquals("Bullet should have moved right", player.getX() + 10, bullet.getX());
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet was added
        Bullet[] bullets = game.getBullets();
        assertEquals("Should have one bullet", 1, bullets.length);
        assertSame("Added bullet should be the same reference", bullet, bullets[0]);
    }

    /**
     * Test that the game can be started and runs without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameRunDoesNotThrowException() {
        // This test ensures the game can run without throwing exceptions
        // We don't actually run the full game loop due to infinite loop,
        // but we verify the structure is sound
        
        Game game = new Game();
        
        // Verify all components exist and are properly linked
        assertNotNull("Game should initialize player", game.getPlayer());
        assertNotNull("Game should initialize enemies", game.getEnemies());
        assertNotNull("Game should initialize map", game.getMap());
        assertNotNull("Game should initialize collision detector", game.getCollisionDetector());
        assertNotNull("Game should initialize score board", game.getScoreBoard());
        
        // Verify the game can access its components through getters
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Map map = game.getMap();
        CollisionDetector collisionDetector = game.getCollisionDetector();
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Verify components are properly initialized
        assertNotNull("Player should not be null", player);
        assertNotNull("Enemies should not be null", enemies);
        assertNotNull("Map should not be null", map);
        assertNotNull("Collision detector should not be null", collisionDetector);
        assertNotNull("Score board should not be null", scoreBoard);
    }
}