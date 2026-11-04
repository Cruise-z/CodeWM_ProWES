import org.junit.Test;
import static org.junit.Assert.*;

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
        // Create a new game instance
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial player tank properties
        Tank player = game.getPlayer();
        assertEquals("Player tank X position should be 100", 100, player.getX());
        assertEquals("Player tank Y position should be 100", 100, player.getY());
        assertEquals("Player tank health should be 50", 50, player.getHealth());
        
        // Verify initial enemy tank properties
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemies", 3, enemies.length);
        assertEquals("First enemy X position should be 200", 200, enemies[0].getX());
        assertEquals("First enemy Y position should be 200", 200, enemies[0].getY());
        assertEquals("First enemy health should be 50", 50, enemies[0].getHealth());
        
        // Verify map properties
        Map map = game.getMap();
        assertEquals("Map width should be 800", 800, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        
        // Verify score board initial state
        ScoreBoard scoreBoard = game.getScoreBoard();
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
    }

    /**
     * Tests one small core rule: tank movement and firing functionality.
     * This validates the fundamental behavior of game entities.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100) with 50 health
        Tank tank = new Tank(100, 100, 50);
        
        // Test initial position
        assertEquals("Initial X position should be 100", 100, tank.getX());
        assertEquals("Initial Y position should be 100", 100, tank.getY());
        assertEquals("Initial health should be 50", 50, tank.getHealth());
        
        // Move the tank
        tank.move();
        
        // Test moved position
        assertEquals("After move, X position should be 105", 105, tank.getX());
        assertEquals("After move, Y position should be 105", 105, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created correctly
        assertNotNull("Bullet should be created when firing", bullet);
        assertEquals("Bullet X position should match tank X", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank Y", 100, bullet.getY());
    }

    /**
     * Tests the basic collision detection rule.
     * Verifies that bullets can hit tanks and reduce their health.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank and set its position to (100, 100)
        Tank player = game.getPlayer();
        player.setX(100);
        player.setY(100);
        
        // Create a bullet at the same position
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that bullet was removed due to collision
        Bullet[] bullets = game.getBullets();
        assertNull("Bullet should be removed after collision", bullets[0]);
        
        // Verify that player health was reduced
        assertEquals("Player health should be reduced by 10", 40, player.getHealth());
    }
}