import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be executed without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply verify that the main method can be called
        // The actual game execution is tested through Game class tests
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests core game logic by verifying that a tank can be created and moved.
     * This validates one small core rule of the system.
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
        
        // Verify tank has moved (coordinates should be different)
        assertNotEquals(initialX, tank.getX());
        assertNotEquals(initialY, tank.getY());
    }

    /**
     * Tests that a bullet can be fired from a tank.
     */
    @Test
    public void testTankFiring() {
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet
        Bullet bullet = tank.fire();
        
        // Verify bullet was created
        assertNotNull(bullet);
        assertEquals(100, bullet.getX());
        assertEquals(100, bullet.getY());
    }

    /**
     * Tests that the game can be instantiated without exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests that the map provides valid boundaries.
     */
    @Test
    public void testMapBoundaries() {
        Map map = new Map();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        assertNotNull(boundaries);
        assertEquals(0, boundaries.x);
        assertEquals(0, boundaries.y);
        assertEquals(800, boundaries.width);
        assertEquals(600, boundaries.height);
    }

    /**
     * Tests that a bullet moves correctly.
     */
    @Test
    public void testBulletMovement() {
        Bullet bullet = new Bullet(100, 100);
        
        // Store initial position
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify bullet moved upwards
        assertEquals(initialY - 10, bullet.getY());
        assertEquals(100, bullet.getX());
    }
}