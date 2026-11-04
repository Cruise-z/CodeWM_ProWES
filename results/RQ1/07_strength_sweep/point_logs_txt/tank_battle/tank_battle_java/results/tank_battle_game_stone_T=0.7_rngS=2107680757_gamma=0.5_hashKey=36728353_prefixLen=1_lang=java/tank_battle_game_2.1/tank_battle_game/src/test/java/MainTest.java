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
    public void testGameInitializationAndRun() {
        // Create and run the game - this should not throw any exceptions
        Game game = new Game();
        game.run();
        
        // Verify that the game components were initialized
        assertNotNull(game);
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getBullets());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests the core rule of tank movement and firing.
     * This verifies one small core rule.
     */
    @Test
    public void testTankMovementAndFiring() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals(100, tank.getX());
        assertEquals(100, tank.getY());
        assertEquals(100, tank.getHealth());
        
        // Move the tank
        tank.move();
        
        // Verify position after moving
        assertEquals(110, tank.getX()); // Moved 10 units right
        assertEquals(100, tank.getY());
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        assertEquals(150, bullet.getX()); // Bullet starts at tank's position + tank width
        assertEquals(125, bullet.getY()); // Bullet starts at tank's center
    }
}