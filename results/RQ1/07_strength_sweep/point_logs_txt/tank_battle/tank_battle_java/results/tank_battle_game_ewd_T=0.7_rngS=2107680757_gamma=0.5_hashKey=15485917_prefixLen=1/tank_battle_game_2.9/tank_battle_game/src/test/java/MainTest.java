import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and run.
     * This validates the core infrastructure setup.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Verify that we can create a game instance without exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Verify initial state of player tank
        assertEquals("Player tank should start with 100 health", 100, game.getPlayer().getHealth());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getX());
        assertEquals("Player tank should start at position (100, 100)", 100, game.getPlayer().getY());
        
        // Verify initial state of enemies
        assertEquals("Should have 3 enemy tanks", 3, game.getEnemies().length);
        for (int i = 0; i < game.getEnemies().length; i++) {
            assertNotNull("Enemy tank " + i + " should be initialized", game.getEnemies()[i]);
            assertEquals("Enemy tank " + i + " should start at correct position", 200 + i * 100, game.getEnemies()[i].getX());
        }
        
        // Verify initial state of bullets
        assertEquals("Should start with no bullets", 0, game.getBullets().length);
        
        // Verify map initialization
        assertNotNull("Map boundaries should be retrievable", game.getMap().getBoundaries());
        
        // Verify score board initialization
        assertEquals("Score should start at 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Test one small core rule: tank movement.
     * This validates the basic movement mechanics of a tank.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100) facing right (0 degrees)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank has moved (using approximate values due to floating point calculations)
        assertNotEquals("Tank X position should change after moving", initialX, tank.getX());
        assertNotEquals("Tank Y position should change after moving", initialY, tank.getY());
        
        // Verify that the tank moved in the correct direction (right)
        assertTrue("Tank should move right (positive X)", tank.getX() > initialX);
        assertEquals("Tank should move straight right (same Y)", initialY, tank.getY());
        
        // Change direction to up (90 degrees) and move again
        tank.setDirection(90);
        int prevX = tank.getX();
        int prevY = tank.getY();
        tank.move();
        
        // Verify movement in upward direction
        assertEquals("Tank should move straight up (same X)", prevX, tank.getX());
        assertTrue("Tank should move up (positive Y)", tank.getY() > prevY);
    }

    /**
     * Test bullet movement functionality.
     * This validates the basic movement mechanics of a bullet.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100) moving right (0 degrees)
        Bullet bullet = new Bullet(100, 100, 0);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet has moved
        assertNotEquals("Bullet X position should change after moving", initialX, bullet.getX());
        assertNotEquals("Bullet Y position should change after moving", initialY, bullet.getY());
        
        // Verify that the bullet moved in the correct direction (right)
        assertTrue("Bullet should move right (positive X)", bullet.getX() > initialX);
        assertEquals("Bullet should move straight right (same Y)", initialY, bullet.getY());
    }
}