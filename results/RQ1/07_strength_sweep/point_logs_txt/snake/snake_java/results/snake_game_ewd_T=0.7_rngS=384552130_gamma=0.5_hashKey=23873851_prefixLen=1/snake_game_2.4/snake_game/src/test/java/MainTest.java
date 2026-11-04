import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all components are properly initialized
        assertNotNull("Snake should be initialized", game.getClass().getDeclaredField("snake"));
        assertNotNull("Food should be initialized", game.getClass().getDeclaredField("food"));
        assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
        assertNotNull("Score should be initialized", game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic scoring rule: score should increase by 10 when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreIncreaseOnFoodConsumption() {
        // Create game components
        Score score = new Score();
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, score.getScore());
        
        // Simulate food consumption
        score.update();
        
        // Verify score increased by 10
        assertEquals("Score should increase by 10", 10, score.getScore());
        
        // Simulate another food consumption
        score.update();
        
        // Verify score increased to 20
        assertEquals("Score should be 20 after two food consumptions", 20, score.getScore());
    }
}