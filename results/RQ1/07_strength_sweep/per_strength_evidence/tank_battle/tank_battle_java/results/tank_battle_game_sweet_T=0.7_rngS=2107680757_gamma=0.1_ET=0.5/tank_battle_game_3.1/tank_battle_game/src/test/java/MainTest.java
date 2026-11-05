/**
 * Test class for the tank game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull(game);
        
        // Test that the player tank is initialized
        Tank player = game.getPlayer(); // This method needs to be added to Game class
        assertNotNull(player);
        
        // Test that enemies are initialized
        Tank[] enemies = game.getEnemies(); // This method needs to be added to Game class
        assertNotNull(enemies);
        assertTrue(enemies.length > 0);
        
        // Test that map is initialized
        Map map = game.getMap(); // This method needs to be added to Game class
        assertNotNull(map);
        
        // Test that collision detector is initialized
        CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
        assertNotNull(collisionDetector);
        
        // Test that score board is initialized
        ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
        assertNotNull(scoreBoard);
    }

    /**
     * Tests a small core rule: collision detection between player and enemy tanks.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testPlayerEnemyCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Get the first enemy tank
        Tank[] enemies = game.getEnemies();
        Tank enemy = enemies[0];
        
        // Verify initial health values
        int initialPlayerHealth = player.getHealth();
        int initialEnemyHealth = enemy.getHealth();
        
        // Move tanks to positions where they would collide
        // Set player at position (100, 100)
        // Set enemy at position (110, 110) - overlapping
        player.setX(100);
        player.setY(100);
        enemy.setX(110);
        enemy.setY(110);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock map with appropriate boundaries
        Map map = new Map();
        
        // Test collision detection
        collisionDetector.detectCollisions(player, enemies, new Bullet[100], map);
        
        // Verify that both tanks took damage
        assertTrue(player.getHealth() < initialPlayerHealth);
        assertTrue(enemy.getHealth() < initialEnemyHealth);
    }

    /**
     * Tests bullet movement and collision with map boundaries.
     */
    @Test
    public void testBulletMovementAndBoundaryCollision() {
        // Create a bullet at a position that will go off-screen
        Bullet bullet = new Bullet(50, 50);
        
        // Verify bullet is initially active
        assertTrue(bullet.isActive());
        
        // Move bullet up multiple times to go off-screen
        for (int i = 0; i < 10; i++) {
            bullet.move();
        }
        
        // Verify bullet is still active before hitting boundary
        assertTrue(bullet.isActive());
        
        // Create a map
        Map map = new Map();
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create bullet array
        Bullet[] bullets = new Bullet[100];
        bullets[0] = bullet;
        
        // Test collision with map boundaries
        collisionDetector.checkBulletMapCollisions(bullets, map);
        
        // Verify bullet is deactivated after hitting boundary
        assertFalse(bullet.isActive());
    }
}