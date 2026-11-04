import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Just ensure the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests core game logic by verifying that a tank can be created and moved.
     * This covers one small core rule related to tank movement.
     */
    @Test
    public void testTankMovementBasic() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify tank moved (simple check - position should change)
        assertTrue(tank.getX() != initialX || tank.getY() != initialY,
                "Tank should have moved after calling move()");
    }

    /**
     * Tests that a bullet can be fired from a tank.
     * This verifies the firing functionality of the Tank class.
     */
    @Test
    public void testTankFiring() {
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet, "Fired bullet should not be null");
        
        // Verify bullet has correct starting position
        assertEquals(100, bullet.getX(), "Bullet should start at tank's X position");
        assertEquals(100, bullet.getY(), "Bullet should start at tank's Y position");
    }

    /**
     * Tests that a game can be instantiated without exceptions.
     * This verifies the basic game initialization.
     */
    @Test
    public void testGameInitialization() {
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game, "Game instance should not be null");
        });
    }

    /**
     * Tests map boundary creation and checking.
     * Verifies the Map class functionality.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        
        // Verify default dimensions
        assertEquals(800, map.getWidth(), "Default map width should be 800");
        assertEquals(600, map.getHeight(), "Default map height should be 600");
        
        // Verify boundaries rectangle
        java.awt.Rectangle boundaries = map.getBoundaries();
        assertEquals(0, boundaries.x, "Boundaries should start at x=0");
        assertEquals(0, boundaries.y, "Boundaries should start at y=0");
        assertEquals(800, boundaries.width, "Boundaries width should be 800");
        assertEquals(600, boundaries.height, "Boundaries height should be 600");
    }

    /**
     * Tests that a bullet moves correctly.
     * Verifies the basic movement functionality of the Bullet class.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet moving right and down
        Bullet bullet = new Bullet(100, 100, 5, 5);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved correctly
        assertEquals(initialX + 5, bullet.getX(), "Bullet should move 5 units in X direction");
        assertEquals(initialY + 5, bullet.getY(), "Bullet should move 5 units in Y direction");
    }
}