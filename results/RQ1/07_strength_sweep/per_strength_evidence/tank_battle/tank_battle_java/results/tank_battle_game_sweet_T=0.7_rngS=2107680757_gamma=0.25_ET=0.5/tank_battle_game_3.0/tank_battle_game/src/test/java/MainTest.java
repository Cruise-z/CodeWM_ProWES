import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core dependency injection and execution flow.
     */
    @Test
    public void testGameInitializationAndExecution() {
        // Create a new game instance - this tests the basic runtime wiring
        Game game = new Game();
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify that the game can be run without exceptions
        // This tests the basic execution flow
        game.run();
        
        // Verify that the score has been updated after game execution
        // This tests one small core rule (scoring)
        assertTrue("Score should be updated after game execution", 
                  game.getScoreBoard().getScore() > 0);
    }
    
    /**
     * Tests the core collision detection rule with a simple scenario.
     * This validates the collision detection logic works correctly.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Get the collision detector
        CollisionDetector collisionDetector = game.getCollisionDetector();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Create a bullet that should collide with the player tank
        // Position the bullet at the player's location
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game's bullet array
        game.getBullets()[0] = bullet;
        
        // Manually set the player tank's position to match the bullet's position
        // This creates a direct collision scenario
        player.move(); // Move player to create a collision
        player.move(); // Move player again to ensure position
        
        // Execute collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that the player took damage
        // This tests the core collision rule: player takes damage when hit
        assertTrue("Player should have taken damage from collision",
                  player.getHealth() < 100);
    }
}