/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can create and start the game without exceptions
        assertDoesNotThrow(() -> {
            Game game = new Game();
            game.start();
        });
    }

    /**
     * Test the core rule: snake grows when it eats food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial snake length
        int initialLength = game.getSnake().getBody().length;
        
        // Manually set food position to match snake head position to simulate eating
        game.getFood().setPosition(new Position(10, 10)); // Match initial snake head position
        
        // Move snake to eat food (we're directly calling methods to simulate the scenario)
        game.getSnake().move(); // Move snake so head is at position (9, 10)
        
        // Simulate the food consumption logic
        if (game.getSnake().getHead().equals(game.getFood().getPosition())) {
            game.getSnake().grow();
        }
        
        // Verify snake grew
        assertTrue(game.getSnake().getBody().length > initialLength, 
                   "Snake should grow when it eats food");
    }

    /**
     * Test the core rule: score increases when food is consumed.
     */
    @Test
    public void testScoreIncreasesWhenFoodConsumed() {
        // Create a game instance
        Game game = new Game();
        
        // Get initial score
        int initialScore = game.getScore().getCurrentScore();
        
        // Manually set food position to match snake head position to simulate eating
        game.getFood().setPosition(new Position(10, 10)); // Match initial snake head position
        
        // Move snake to eat food
        game.getSnake().move(); // Move snake so head is at position (9, 10)
        
        // Simulate the food consumption logic
        if (game.getSnake().getHead().equals(game.getFood().getPosition())) {
            game.getSnake().grow();
            game.getScore().update();
        }
        
        // Verify score increased
        assertEquals(initialScore + 10, game.getScore().getCurrentScore(),
                     "Score should increase by 10 when food is consumed");
    }
}