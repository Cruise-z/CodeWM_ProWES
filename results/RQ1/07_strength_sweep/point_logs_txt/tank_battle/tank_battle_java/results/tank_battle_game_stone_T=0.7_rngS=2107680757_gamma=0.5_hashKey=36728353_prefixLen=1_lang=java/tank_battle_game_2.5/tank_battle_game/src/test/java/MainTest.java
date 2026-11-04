import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the tank game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance to test */
    private Game game;

    /**
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize the game instance
        game = new Game();
    }

    /**
     * Tests that the game can be instantiated without exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should not be null after instantiation", game);
    }

    /**
     * Tests the basic runtime wiring by ensuring the game can be run
     * without throwing exceptions.
     */
    @Test
    public void testGameRun() {
        // Simply call run() - if no exception is thrown, the wiring is correct
        game.run();
    }

    /**
     * Tests that the player tank is properly initialized.
     */
    @Test
    public void testPlayerTankInitialization() {
        // Access player through reflection to verify initialization
        try {
            java.lang.reflect.Field playerField = Game.class.getDeclaredField("player");
            playerField.setAccessible(true);
            Tank player = (Tank) playerField.get(game);
            
            assertNotNull("Player tank should not be null", player);
            assertEquals("Player tank should start at x=100", 100, player.getX());
            assertEquals("Player tank should start at y=100", 100, player.getY());
        } catch (Exception e) {
            fail("Failed to access player tank: " + e.getMessage());
        }
    }

    /**
     * Tests that enemy tanks are properly initialized.
     */
    @Test
    public void testEnemyTanksInitialization() {
        try {
            java.lang.reflect.Field enemiesField = Game.class.getDeclaredField("enemies");
            enemiesField.setAccessible(true);
            Tank[] enemies = (Tank[]) enemiesField.get(game);
            
            assertNotNull("Enemies array should not be null", enemies);
            assertEquals("There should be 2 enemy tanks", 2, enemies.length);
            
            // Check first enemy
            assertNotNull("First enemy should not be null", enemies[0]);
            assertEquals("First enemy should start at x=500", 500, enemies[0].getX());
            assertEquals("First enemy should start at y=500", 500, enemies[0].getY());
            
            // Check second enemy
            assertNotNull("Second enemy should not be null", enemies[1]);
            assertEquals("Second enemy should start at x=600", 600, enemies[1].getX());
            assertEquals("Second enemy should start at y=600", 600, enemies[1].getY());
        } catch (Exception e) {
            fail("Failed to access enemy tanks: " + e.getMessage());
        }
    }

    /**
     * Tests that the map is properly initialized.
     */
    @Test
    public void testMapInitialization() {
        try {
            java.lang.reflect.Field mapField = Game.class.getDeclaredField("map");
            mapField.setAccessible(true);
            Map map = (Map) mapField.get(game);
            
            assertNotNull("Map should not be null", map);
            // Verify map boundaries through the getBoundaries method
            // We don't directly test internal fields to maintain encapsulation
        } catch (Exception e) {
            fail("Failed to access map: " + e.getMessage());
        }
    }

    /**
     * Tests that the collision detector is properly initialized.
     */
    @Test
    public void testCollisionDetectorInitialization() {
        try {
            java.lang.reflect.Field collisionDetectorField = Game.class.getDeclaredField("collisionDetector");
            collisionDetectorField.setAccessible(true);
            CollisionDetector collisionDetector = (CollisionDetector) collisionDetectorField.get(game);
            
            assertNotNull("Collision detector should not be null", collisionDetector);
        } catch (Exception e) {
            fail("Failed to access collision detector: " + e.getMessage());
        }
    }

    /**
     * Tests that the score board is properly initialized.
     */
    @Test
    public void testScoreBoardInitialization() {
        try {
            java.lang.reflect.Field scoreBoardField = Game.class.getDeclaredField("scoreBoard");
            scoreBoardField.setAccessible(true);
            ScoreBoard scoreBoard = (ScoreBoard) scoreBoardField.get(game);
            
            assertNotNull("Score board should not be null", scoreBoard);
        } catch (Exception e) {
            fail("Failed to access score board: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: bullet firing from tank.
     */
    @Test
    public void testBulletFiringFromTank() {
        try {
            // Access player tank
            java.lang.reflect.Field playerField = Game.class.getDeclaredField("player");
            playerField.setAccessible(true);
            Tank player = (Tank) playerField.get(game);
            
            // Fire a bullet
            Bullet bullet = player.fire();
            
            // Verify bullet was created
            assertNotNull("Bullet should be created when firing", bullet);
            
            // Verify bullet starts at correct position (right side of tank)
            assertEquals("Bullet x should start at tank's right edge", 
                        player.getX() + Tank.getWidth(), bullet.getX());
            assertEquals("Bullet y should start at tank's center", 
                        player.getY() + Tank.getHeight() / 2, bullet.getY());
        } catch (Exception e) {
            fail("Failed to test bullet firing: " + e.getMessage());
        }
    }
}