import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that the game components were initialized properly
        assertNotNull("Player tank should be initialized", game.getPlayer());
        assertNotNull("Enemies array should be initialized", game.getEnemies());
        assertNotNull("Bullets array should be initialized", game.getBullets());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Collision detector should be initialized", game.getCollisionDetector());
        assertNotNull("Score board should be initialized", game.getScoreBoard());
        
        // Run the game once - this should not throw any exceptions
        game.run();
    }

    /**
     * Test the core rule: collision detection between bullet and tank.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (110, 110) - close enough to collide
        Tank tank = new Tank(110, 110);
        
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create arrays to pass to detectCollisions
        Bullet[] bullets = {bullet};
        Tank[] enemies = {tank};
        Tank player = null; // No player for this test
        Map map = new Map(); // Create a map
        
        // Run collision detection
        detector.detectCollisions(bullets, enemies, player, map);
        
        // Get collision results
        boolean[] collisions = detector.getCollisions();
        
        // Verify that a collision was detected
        assertTrue("A collision should be detected between bullet and tank", 
                   collisions[0]);
    }

    /**
     * Test the core rule: score updates when enemy is hit.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testScoreUpdateWhenEnemyHit() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Create a collision array indicating one enemy was hit
        boolean[] collisions = {true};
        
        // Update score based on collisions
        scoreBoard.updateScore(collisions);
        
        // Verify that score was updated correctly
        assertEquals("Score should be incremented by 100 points", 
                     100, scoreBoard.getScore());
    }
}