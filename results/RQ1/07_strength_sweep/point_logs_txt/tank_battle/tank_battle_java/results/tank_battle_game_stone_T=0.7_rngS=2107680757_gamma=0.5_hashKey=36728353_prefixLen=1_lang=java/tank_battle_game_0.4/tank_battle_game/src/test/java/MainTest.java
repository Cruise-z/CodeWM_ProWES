import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        assertNotNull("Game should be initialized", game);
        
        // Verify that game entities are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests a small core rule: bullet movement.
     * Verifies that bullets move correctly when their move() method is called.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at a specific position
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly (should move right by 10 units)
        assertEquals("Bullet X position should increase by 10", initialX + 10, bullet.getX());
        assertEquals("Bullet Y position should remain the same", initialY, bullet.getY());
    }

    /**
     * Tests a small core rule: tank movement.
     * Verifies that tanks move correctly when their move() method is called.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at a specific position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly (should move right by 5 units)
        assertEquals("Tank X position should increase by 5", initialX + 5, tank.getX());
        assertEquals("Tank Y position should remain the same", initialY, tank.getY());
    }

    /**
     * Tests a small core rule: collision detection between bullet and map boundaries.
     * Verifies that bullets outside map boundaries are properly removed.
     */
    @Test
    public void testBulletOutOfBoundsRemoval() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet positioned outside the map boundaries
        Bullet bullet = new Bullet(-10, 100); // Positioned left of the map
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Get the bullets array
        Bullet[] bullets = game.getBullets();
        
        // Find our bullet in the array
        Bullet foundBullet = null;
        for (Bullet b : bullets) {
            if (b == bullet) {
                foundBullet = b;
                break;
            }
        }
        
        // Verify that the bullet was added
        assertNotNull("Bullet should be in the game", foundBullet);
        
        // Simulate collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the bullet was removed (should be null after collision detection)
        boolean bulletRemoved = false;
        for (Bullet b : bullets) {
            if (b == bullet) {
                bulletRemoved = true;
                break;
            }
        }
        
        // Since the bullet is out of bounds, it should be removed
        assertFalse("Bullet should be removed when out of bounds", bulletRemoved);
    }

    /**
     * Tests that the score board correctly increments score.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Store initial score
        int initialScore = scoreBoard.getScore();
        
        // Update score
        scoreBoard.updateScore();
        
        // Verify that score increased correctly
        assertEquals("Score should increase by 10", initialScore + 10, scoreBoard.getScore());
    }
}