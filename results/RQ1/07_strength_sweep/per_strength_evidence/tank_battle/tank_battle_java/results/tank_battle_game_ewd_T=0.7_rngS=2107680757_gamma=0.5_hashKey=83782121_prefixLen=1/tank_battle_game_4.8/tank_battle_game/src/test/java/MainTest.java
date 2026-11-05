import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Tank Game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main entry point can be executed without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Since Main.main() is void and doesn't throw exceptions in our simple case,
        // we just verify that it doesn't crash immediately
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test core game rule: collision detection between tank and bullet.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testCollisionDetection() {
        // Create game components
        Map map = new Map();
        Tank player = new Tank(100, 100);
        Bullet bullet = new Bullet(115, 100, 1, 0); // Close enough to collide
        
        // Create collision detector
        CollisionDetector collisionDetector = new CollisionDetector();
        
        // Create a minimal game instance for testing
        Game game = new Game() {
            @Override
            public Tank getPlayer() {
                return player;
            }
            
            @Override
            public Tank[] getEnemies() {
                return new Tank[0];
            }
            
            @Override
            public Bullet[] getBullets() {
                return new Bullet[]{bullet};
            }
            
            @Override
            public Map getMap() {
                return map;
            }
            
            @Override
            public CollisionDetector getCollisionDetector() {
                return collisionDetector;
            }
            
            @Override
            public ScoreBoard getScoreBoard() {
                return new ScoreBoard();
            }
        };
        
        // Store initial health
        int initialPlayerHealth = player.getHealth();
        
        // Run collision detection
        collisionDetector.detectCollisions(game);
        
        // Verify that player health decreased due to collision
        assertTrue(player.getHealth() < initialPlayerHealth, 
            "Player health should decrease after collision");
    }
}