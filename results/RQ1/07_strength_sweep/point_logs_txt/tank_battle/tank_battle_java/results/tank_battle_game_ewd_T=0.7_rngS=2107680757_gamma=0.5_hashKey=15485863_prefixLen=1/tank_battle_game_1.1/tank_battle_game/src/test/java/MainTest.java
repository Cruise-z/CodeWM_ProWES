/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndRun() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify that enemies array has correct size
        assertEquals(3, game.getEnemies().length);
        
        // Verify that initial bullets array is empty
        assertEquals(0, game.getBullets().length);
        
        // Verify that map boundaries are correctly set
        Rectangle boundaries = game.getMap().getBoundaries();
        assertEquals(0, boundaries.getX());
        assertEquals(0, boundaries.getY());
        assertEquals(800, boundaries.getWidth());
        assertEquals(600, boundaries.getHeight());
    }

    /**
     * Tests the core collision detection rule.
     * Verifies that bullets correctly collide with tanks.
     */
    public void testCollisionDetectionRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at the same position as the player tank
        Tank player = game.getPlayer();
        Bullet bullet = new Bullet(player.getX(), player.getY());
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals(1, game.getBullets().length);
        
        // Store initial health
        int initialPlayerHealth = player.getHealth();
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that player health was reduced
        assertEquals(initialPlayerHealth - 10, player.getHealth());
        
        // Verify that bullet was removed
        assertEquals(0, game.getBullets().length);
    }
}