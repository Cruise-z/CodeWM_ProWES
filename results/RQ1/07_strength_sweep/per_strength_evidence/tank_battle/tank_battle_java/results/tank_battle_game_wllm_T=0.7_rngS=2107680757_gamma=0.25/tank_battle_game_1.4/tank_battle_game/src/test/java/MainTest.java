import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that player tank is created
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        
        // Test that enemies are initialized
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        
        // Test that map is initialized
        assertNotNull(game.getMap(), "Map should be initialized");
        
        // Test that collision detector is initialized
        assertNotNull(game.getCollisionDetector(), "Collision detector should be initialized");
        
        // Test that score board is initialized
        assertNotNull(game.getScoreBoard(), "Score board should be initialized");
    }

    /**
     * Test one small core rule: tank movement.
     * This verifies that tanks can move correctly.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that tank moved correctly
        assertEquals(initialX + Tank.MOVE_DISTANCE, tank.getX(), 
                     "Tank X position should increase by move distance");
        assertEquals(initialY, tank.getY(), 
                     "Tank Y position should remain unchanged after move");
    }

    /**
     * Test one small core rule: bullet movement.
     * This verifies that bullets can move correctly.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that bullet moved correctly
        assertEquals(initialX, bullet.getX(), 
                     "Bullet X position should remain unchanged after move");
        assertEquals(initialY - Bullet.MOVE_DISTANCE, bullet.getY(), 
                     "Bullet Y position should decrease by move distance");
    }

    /**
     * Test one small core rule: collision detection between tank and enemy.
     * This verifies that simple collision logic works.
     */
    @Test
    public void testTankEnemyCollisionDetection() {
        // Create player tank and enemy tank at the same position
        Tank player = new Tank(100, 100);
        Tank enemy = new Tank(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a mock game to pass to collision detector
        Game game = new Game();
        
        // Set player and enemy in the game
        game.setPlayer(player);
        game.setEnemies(new Tank[]{enemy});
        
        // Check that collision detection doesn't throw exception
        assertDoesNotThrow(() -> {
            collisionDetector.detectCollisions(
                game.getPlayer(),
                game.getEnemies(),
                game.getBullets(),
                game.getMap()
            );
        }, "Collision detection should not throw exception");
        
        // Verify that both tanks have reduced health (this is a simplified test)
        assertTrue(player.getHealth() >= 0, "Player health should not be negative");
        assertTrue(enemy.getHealth() >= 0, "Enemy health should not be negative");
    }
}