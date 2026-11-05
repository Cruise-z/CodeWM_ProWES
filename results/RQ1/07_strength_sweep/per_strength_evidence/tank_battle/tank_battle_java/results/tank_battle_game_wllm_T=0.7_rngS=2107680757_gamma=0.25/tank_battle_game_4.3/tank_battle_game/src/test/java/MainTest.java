import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the tank game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndBasicRun() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be initialized successfully");
        
        // Test that game entities are properly created
        assertNotNull(game.getPlayer(), "Player tank should be initialized");
        assertNotNull(game.getEnemies(), "Enemy tanks should be initialized");
        assertNotNull(game.getBullets(), "Bullets array should be initialized");
        assertNotNull(game.getMap(), "Map should be initialized");
        assertNotNull(game.getCollisionDetector(), "CollisionDetector should be initialized");
        assertNotNull(game.getScoreBoard(), "ScoreBoard should be initialized");
    }

    /**
     * Test the core collision detection rule between bullet and tank.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testBulletTankCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Create a tank at position (100, 100) - same position for collision
        Tank tank = new Tank(100, 100);
        
        // Test collision detection
        boolean collision = detector.isColliding(bullet, tank);
        assertTrue(collision, "Bullet and tank at same position should collide");
        
        // Create a tank at position (120, 120) - no collision expected
        Tank tankNoCollision = new Tank(120, 120);
        boolean noCollision = detector.isColliding(bullet, tankNoCollision);
        assertFalse(noCollision, "Bullet and tank at different positions should not collide");
    }
    
    /**
     * Test the core collision detection rule between bullet and map boundaries.
     * This verifies another small core rule functionality.
     */
    @Test
    public void testBulletMapBoundaryCollisionDetection() {
        // Create a collision detector
        CollisionDetector detector = new CollisionDetector();
        
        // Create a map
        Map map = new Map();
        
        // Create a bullet inside the map boundaries
        Bullet bulletInside = new Bullet(400, 300);
        
        // Create a bullet outside the map boundaries
        Bullet bulletOutside = new Bullet(900, 300); // Outside right boundary
        
        // Test collision detection
        boolean insideCollision = detector.isColliding(bulletInside, map);
        assertFalse(insideCollision, "Bullet inside map should not collide with boundaries");
        
        boolean outsideCollision = detector.isColliding(bulletOutside, map);
        assertTrue(outsideCollision, "Bullet outside map should collide with boundaries");
    }
    
    /**
     * Test basic tank movement functionality.
     */
    @Test
    public void testTankMovement() {
        // Create a tank at position (100, 100)
        Tank tank = new Tank(100, 100);
        
        // Store original position
        int originalX = tank.getX();
        int originalY = tank.getY();
        
        // Move the tank
        tank.move();
        
        // Check that tank moved correctly
        assertEquals(originalX + Tank.MOVE_DISTANCE, tank.getX(), 
                     "Tank should move horizontally by MOVE_DISTANCE");
        assertEquals(originalY, tank.getY(), 
                     "Tank should not move vertically during horizontal movement");
    }
    
    /**
     * Test basic bullet movement functionality.
     */
    @Test
    public void testBulletMovement() {
        // Create a bullet at position (100, 100)
        Bullet bullet = new Bullet(100, 100);
        
        // Store original position
        int originalX = bullet.getX();
        int originalY = bullet.getY();
        
        // Move the bullet
        bullet.move();
        
        // Check that bullet moved correctly
        assertEquals(originalX, bullet.getX(), 
                     "Bullet should not move horizontally during vertical movement");
        assertEquals(originalY - Bullet.MOVE_DISTANCE, bullet.getY(), 
                     "Bullet should move vertically by MOVE_DISTANCE");
    }
    
    /**
     * Test score board functionality.
     */
    @Test
    public void testScoreBoard() {
        // Create a score board
        ScoreBoard scoreBoard = new ScoreBoard();
        
        // Check initial score
        assertEquals(0, scoreBoard.getScore(), "Initial score should be zero");
        
        // Add some points
        scoreBoard.addScore(100);
        assertEquals(100, scoreBoard.getScore(), "Score should be updated after adding points");
        
        // Add more points
        scoreBoard.addScore(50);
        assertEquals(150, scoreBoard.getScore(), "Score should accumulate correctly");
        
        // Reset score
        scoreBoard.resetScore();
        assertEquals(0, scoreBoard.getScore(), "Score should be reset to zero");
    }
}