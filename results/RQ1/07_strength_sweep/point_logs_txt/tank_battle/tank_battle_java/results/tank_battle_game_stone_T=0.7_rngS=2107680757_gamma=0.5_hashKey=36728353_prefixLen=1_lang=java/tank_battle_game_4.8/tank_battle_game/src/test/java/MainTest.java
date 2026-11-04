import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Set up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize the game instance
        this.game = new Game();
    }

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated
     * and its methods can be called without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndBasicMethodCall() {
        // Verify that the game instance was created successfully
        assertNotNull("Game instance should not be null", game);
        
        // Verify that the player tank was initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        
        // Verify that the enemies array was initialized
        assertNotNull("Enemies array should not be null", game.getEnemies());
        
        // Verify that the bullets array was initialized
        assertNotNull("Bullets array should not be null", game.getBullets());
        
        // Verify that the map was initialized
        assertNotNull("Map should not be null", game.getMap());
        
        // Verify that the collision detector was initialized
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        
        // Verify that the score board was initialized
        assertNotNull("Score board should not be null", game.getScoreBoard());
    }

    /**
     * Test one small core rule: collision detection between player and enemy tanks.
     * This verifies that the collision detection logic works correctly for a simple case.
     */
    @Test
    public void testTankCollisionDetection() {
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Get the first enemy tank
        Tank[] enemies = game.getEnemies();
        Tank enemy = enemies[0];
        
        // Ensure tanks are not null
        assertNotNull("Player tank should not be null", player);
        assertNotNull("Enemy tank should not be null", enemy);
        
        // Store original health values
        int originalPlayerHealth = player.getHealth();
        int originalEnemyHealth = enemy.getHealth();
        
        // Simulate a collision by moving tanks to overlapping positions
        // Move player tank to overlap with enemy tank
        player.setX(500);
        player.setY(500);
        
        // Move enemy tank to overlap with player tank
        enemy.setX(520);
        enemy.setY(520);
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(
            player, 
            enemies, 
            game.getBullets(), 
            game.getMap()
        );
        
        // Check that health has been reduced for both tanks
        assertTrue("Player health should be reduced after collision",
            player.getHealth() < originalPlayerHealth);
        assertTrue("Enemy health should be reduced after collision",
            enemy.getHealth() < originalEnemyHealth);
    }

    /**
     * Test that the game can be run without throwing exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameRunMethod() {
        // This test verifies that the run method executes without throwing an exception
        try {
            game.run();
        } catch (Exception e) {
            fail("Game.run() should not throw an exception: " + e.getMessage());
        }
    }
}