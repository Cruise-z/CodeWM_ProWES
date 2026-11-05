/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    public void testGameInitializationAndRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Run the game once (simulated tick)
        game.run();
        
        // If we reach here without exception, the basic wiring works
        assert true;
    }

    /**
     * Test the core rule: bullet collision with tank.
     * This verifies one small core rule implementation.
     */
    public void testBulletTankCollision() {
        // Create a tank and a bullet
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(100, 100);
        
        // Create a collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Before collision, tank should have full health
        int initialHealth = tank.getHealth();
        assert initialHealth == 100 : "Tank should start with full health";
        
        // Detect collision
        collisionDetector.checkTankCollision(bullet, tank);
        
        // After collision, tank should have reduced health
        int finalHealth = tank.getHealth();
        assert finalHealth == 75 : "Tank should lose 25 health after collision";
    }
}