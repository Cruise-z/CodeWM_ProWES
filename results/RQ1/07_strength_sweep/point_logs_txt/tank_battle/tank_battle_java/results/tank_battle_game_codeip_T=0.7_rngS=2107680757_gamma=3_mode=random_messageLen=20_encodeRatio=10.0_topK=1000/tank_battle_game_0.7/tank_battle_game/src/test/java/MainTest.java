import static org.junit.Assert.*;

import org.junit.Test;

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
        
        // Verify that all required components are properly initialized
        assertNotNull("Player tank should not be null", game.getPlayer());
        assertNotNull("Enemies array should not be null", game.getEnemies());
        assertNotNull("Map should not be null", game.getMap());
        assertNotNull("Collision detector should not be null", game.getCollisionDetector());
        assertNotNull("Score board should not be null", game.getScoreBoard());
        
        // Verify initial state
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify enemy tanks are created
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should not be null", game.getEnemies()[i]);
        }
        
        // Verify initial bullets array is empty
        assertNotNull("Bullets array should not be null", game.getBullets());
        assertEquals("Should start with no bullets", 0, game.getBullets().length);
    }

    /**
     * Tests one small core rule: bullet movement and boundary checking.
     * This verifies the core functionality of bullet behavior.
     */
    @Test
    public void testBulletMovementAndBoundaryCheck() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at a known position
        Bullet bullet = new Bullet(100, 100);
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Verify bullet was added
        assertEquals("Should have 1 bullet after adding", 1, game.getBullets().length);
        assertSame("Added bullet should be the same reference", bullet, game.getBullets()[0]);
        
        // Move the bullet once
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals("Bullet X should have increased by 1", 101, bullet.getX());
        assertEquals("Bullet Y should remain the same", 100, bullet.getY());
        
        // Test boundary checking with a bullet that goes out of bounds
        // First, create a bullet near the boundary
        Bullet boundaryBullet = new Bullet(799, 599);
        game.addBullet(boundaryBullet);
        
        // Verify it's within bounds initially
        assertTrue("Bullet should be within map boundaries initially",
                game.getMap().isWithinBoundaries(boundaryBullet.getX(), boundaryBullet.getY()));
        
        // Move it beyond boundary
        boundaryBullet.move(); // Should move to (800, 599)
        
        // Verify it's still within bounds
        assertTrue("Bullet should still be within map boundaries",
                game.getMap().isWithinBoundaries(boundaryBullet.getX(), boundaryBullet.getY()));
        
        // Move it again to exceed boundary
        boundaryBullet.move(); // Should move to (801, 599)
        
        // Verify it's now out of bounds
        assertFalse("Bullet should be out of map boundaries",
                game.getMap().isWithinBoundaries(boundaryBullet.getX(), boundaryBullet.getY()));
    }

    /**
     * Tests tank movement and firing functionality.
     * This verifies the core tank behavior.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a game instance
        Game game = new Game();
        
        // Get the player tank
        Tank player = game.getPlayer();
        
        // Verify initial position
        assertEquals("Player should start at position (100, 100)", 100, player.getX());
        assertEquals("Player should start at position (100, 100)", 100, player.getY());
        
        // Move the player tank
        player.move();
        
        // Verify position changed
        assertEquals("Player X should have increased by 1", 101, player.getX());
        assertEquals("Player Y should remain the same", 100, player.getY());
        
        // Fire a bullet from the player
        Bullet bullet = player.fire();
        
        // Verify bullet was created at correct position
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet should start at player's position", player.getX(), bullet.getX());
        assertEquals("Bullet should start at player's position", player.getY(), bullet.getY());
        
        // Verify bullet is not yet in the game's bullet array
        assertEquals("Bullet should not be in game yet", 0, game.getBullets().length);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Verify bullet is now in the game
        assertEquals("Should have 1 bullet in game", 1, game.getBullets().length);
        assertSame("Bullet should be same reference", bullet, game.getBullets()[0]);
    }
}