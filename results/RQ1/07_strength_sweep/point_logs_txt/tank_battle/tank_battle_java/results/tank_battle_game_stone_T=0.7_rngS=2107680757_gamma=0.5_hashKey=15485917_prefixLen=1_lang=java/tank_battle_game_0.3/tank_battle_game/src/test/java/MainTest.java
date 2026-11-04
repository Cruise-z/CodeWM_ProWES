import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance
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
        
        // Verify enemy positions
        Tank[] enemies = game.getEnemies();
        assertEquals("Should have 3 enemies", 3, enemies.length);
        assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getX());
        assertEquals("First enemy should start at position (200, 200)", 200, enemies[0].getY());
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, game.getScoreBoard().getScore());
    }

    /**
     * Tests one small core rule: tank movement.
     * This verifies that tanks can move as expected.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Verify initial position
        assertEquals("Tank should start at x=100", 100, tank.getX());
        assertEquals("Tank should start at y=100", 100, tank.getY());
        
        // Move the tank
        tank.move();
        
        // Verify new position (tank moves right by 5 units)
        assertEquals("Tank should have moved right by 5 units", 105, tank.getX());
        assertEquals("Tank y position should remain unchanged", 100, tank.getY());
    }

    /**
     * Tests one small core rule: bullet creation and movement.
     * This verifies that bullets can be fired and moved correctly.
     */
    @Test
    public void testBulletCreationAndMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Fire a bullet from the tank
        Bullet bullet = tank.fire();
        
        // Verify bullet was created at correct position
        assertNotNull("Bullet should not be null", bullet);
        assertEquals("Bullet should start at same x as tank", 100, bullet.getX());
        assertEquals("Bullet should start at same y as tank", 100, bullet.getY());
        
        // Move the bullet
        bullet.move();
        
        // Verify new position (bullet moves up by 10 units)
        assertEquals("Bullet should have moved up by 10 units", 100, bullet.getX());
        assertEquals("Bullet should have moved up by 10 units", 90, bullet.getY());
    }

    /**
     * Tests one small core rule: collision detection between bullet and tank.
     * This verifies that collision detection works for simple cases.
     */
    @Test
    public void testSimpleCollisionDetection() {
        // Create a game instance
        Game game = new Game();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Add the bullet to the game
        game.addBullet(bullet);
        
        // Create an enemy tank at position (110, 110)
        Tank enemy = new Tank(110, 110);
        
        // Set enemy health
        enemy.setHealth(100);
        
        // Manually set the enemy in the game's enemies array
        game.getEnemies()[0] = enemy;
        
        // Run collision detection
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that collision detection did not affect the enemy since distance > 20
        assertEquals("Enemy health should remain unchanged", 100, enemy.getHealth());
        
        // Now create a bullet closer to the enemy
        Bullet closeBullet = new Bullet(115, 115);
        game.addBullet(closeBullet);
        
        // Run collision detection again
        game.getCollisionDetector().detectCollisions(game);
        
        // Verify that collision detection reduced enemy health
        assertEquals("Enemy health should be reduced by 25", 75, enemy.getHealth());
    }

    /**
     * Tests one small core rule: score updates.
     * This verifies that score is updated correctly when events occur.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, scoreBoard.getScore());
        
        // Update score by 10 points
        scoreBoard.updateScore(10);
        
        // Verify score was updated
        assertEquals("Score should be 10 after adding 10 points", 10, scoreBoard.getScore());
        
        // Update score by another 5 points
        scoreBoard.updateScore(5);
        
        // Verify score was updated again
        assertEquals("Score should be 15 after adding 5 more points", 15, scoreBoard.getScore());
    }
}