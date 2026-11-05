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
        // Verify that we can create a game instance
        Game game = new Game();
        assertNotNull("Game should be instantiated successfully", game);
        
        // Verify that game components are properly initialized
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
    }

    /**
     * Tests a small core rule: bullet movement.
     * This verifies that bullets move correctly when moved.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (10, 20)
        Bullet bullet = new Bullet(10, 20);
        
        // Verify initial position
        assertEquals("Bullet X position should match initial value", 10, bullet.getX());
        assertEquals("Bullet Y position should match initial value", 20, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify new position after movement
        assertEquals("Bullet X position should have increased by 1", 11, bullet.getX());
        assertEquals("Bullet Y position should remain the same", 20, bullet.getY());
    }

    /**
     * Tests tank movement.
     * This verifies that tanks move correctly when moved.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (50, 60)
        Tank tank = new Tank(50, 60);
        
        // Verify initial position
        assertEquals("Tank X position should match initial value", 50, tank.getX());
        assertEquals("Tank Y position should match initial value", 60, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify new position after movement
        assertEquals("Tank X position should have increased by 1", 51, tank.getX());
        assertEquals("Tank Y position should remain the same", 60, tank.getY());
    }

    /**
     * Tests that the game can fire a bullet from a tank.
     * This verifies the firing mechanism works correctly.
     */
    @Test
    public void testTankFiring() {
        // Create a tank at position (100, 150)
        Tank tank = new Tank(100, 150);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull("A bullet should be fired", bullet);
        
        // Verify that the bullet was fired from the tank's position
        assertEquals("Bullet X position should match tank's X position", 100, bullet.getX());
        assertEquals("Bullet Y position should match tank's Y position", 150, bullet.getY());
    }
}