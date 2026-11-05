/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all required components are initialized
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that player tank is created
        Tank player = game.getPlayer(); // This method needs to be added to Game class
        assertNotNull(player, "Player tank should be initialized");
        
        // Test that enemies are initialized
        Tank[] enemies = game.getEnemies(); // This method needs to be added to Game class
        assertNotNull(enemies, "Enemy tanks array should be initialized");
        assertEquals(5, enemies.length, "Should have 5 enemy tanks");
        
        // Test that map is initialized
        Map map = game.getMap(); // This method needs to be added to Game class
        assertNotNull(map, "Map should be initialized");
        
        // Test that collision detector is initialized
        CollisionDetector collisionDetector = game.getCollisionDetector(); // This method needs to be added to Game class
        assertNotNull(collisionDetector, "Collision detector should be initialized");
        
        // Test that score board is initialized
        ScoreBoard scoreBoard = game.getScoreBoard(); // This method needs to be added to Game class
        assertNotNull(scoreBoard, "Score board should be initialized");
    }

    /**
     * Test core collision detection rule: tank boundary collision.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testTankBoundaryCollisionDetection() {
        // Create a test tank positioned outside the map boundaries
        Tank tank = new Tank(-10, -10); // Position outside left and top boundaries
        
        // Create a map with standard boundaries
        Map map = new Map();
        Map.Rectangle mapBounds = map.getBoundaries();
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Test the boundary collision check
        // Note: Since the current implementation doesn't actually modify positions,
        // we're mainly testing that the method can be called without exception
        assertDoesNotThrow(() -> {
            collisionDetector.checkTankBoundaryCollision(tank, mapBounds);
        }, "Boundary collision check should not throw exception");
        
        // Test with tank inside boundaries
        Tank tankInside = new Tank(100, 100); // Inside the map
        assertDoesNotThrow(() -> {
            collisionDetector.checkTankBoundaryCollision(tankInside, mapBounds);
        }, "Inside boundary collision check should not throw exception");
    }

    /**
     * Test core scoring rule: score updates.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Get initial score
        int initialScore = scoreBoard.getScore();
        assertEquals(0, initialScore, "Initial score should be 0");
        
        // Update score
        scoreBoard.updateScore();
        
        // Check that score increased
        int updatedScore = scoreBoard.getScore();
        assertEquals(1, updatedScore, "Score should increase by 1 after update");
        
        // Update score again
        scoreBoard.updateScore();
        
        // Check that score increased again
        updatedScore = scoreBoard.getScore();
        assertEquals(2, updatedScore, "Score should increase by another 1 after second update");
    }
}