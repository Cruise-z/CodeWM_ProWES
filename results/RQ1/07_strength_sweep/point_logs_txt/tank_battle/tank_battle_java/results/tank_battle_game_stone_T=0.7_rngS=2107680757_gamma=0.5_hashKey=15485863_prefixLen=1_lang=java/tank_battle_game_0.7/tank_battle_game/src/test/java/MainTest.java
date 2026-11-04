/**
 * Protocol test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated and run.
     */
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that game entities are properly initialized
        assertNotNull(game.getPlayer());
        assertNotNull(game.getEnemies());
        assertNotNull(game.getMap());
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
        
        // Verify that the game has default tanks
        assertEquals(3, game.getEnemies().length);
        
        // Verify that initially there are no bullets
        assertEquals(0, game.getBullets().length);
        
        // Verify that the game systems are properly initialized
        assertNotNull(game.getCollisionDetector());
        assertNotNull(game.getScoreBoard());
    }

    /**
     * Tests one small core rule: bullet movement.
     * This verifies that bullets move correctly after being fired.
     */
    public void testBulletMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify that a bullet was created
        assertNotNull(bullet);
        
        // Store initial position
        int initialX = bullet.getX();
        int initialY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Verify that the bullet moved correctly
        assertEquals(initialX + 10, bullet.getX());
        assertEquals(initialY, bullet.getY());
    }

    /**
     * Tests one small core rule: tank movement.
     * This verifies that tanks move correctly.
     */
    public void testTankMovement() {
        // Create a tank at a known position
        Tank tank = new Tank(100, 100);
        
        // Store initial position
        int initialX = tank.getX();
        int initialY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Verify that the tank moved correctly
        assertEquals(initialX + 5, tank.getX());
        assertEquals(initialY, tank.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that collision detection works for a simple case.
     */
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a tank and a bullet at known positions
        Tank tank = new Tank(100, 100);
        Bullet bullet = new Bullet(110, 110); // Positioned to collide with tank
        
        // Add bullet to game
        game.addBullet(bullet);
        
        // Manually set tank health to verify damage
        tank.setHealth(100);
        
        // Simulate collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that the tank took damage
        assertEquals(90, tank.getHealth());
    }

    /**
     * Tests one small core rule: score updates.
     * This verifies that the score board updates correctly.
     */
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create a game instance
        Game game = new Game();
        
        // Set up an enemy tank with low health to simulate destruction
        Tank[] enemies = game.getEnemies();
        if (enemies.length > 0) {
            enemies[0].setHealth(0);
        }
        
        // Update score
        scoreBoard.updateScore(game);
        
        // Verify that score was updated
        assertEquals(100, scoreBoard.getScore());
    }

    /**
     * Helper method to assert that an object is not null.
     */
    private void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError("Expected object to be non-null");
        }
    }

    /**
     * Helper method to assert that two integers are equal.
     */
    private void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + ", but got " + actual);
        }
    }

    /**
     * Helper method to assert that two arrays have the same length.
     */
    private void assertEquals(int expectedLength, Object[] actualArray) {
        if (expectedLength != actualArray.length) {
            throw new AssertionError("Expected array length " + expectedLength + ", but got " + actualArray.length);
        }
    }
}