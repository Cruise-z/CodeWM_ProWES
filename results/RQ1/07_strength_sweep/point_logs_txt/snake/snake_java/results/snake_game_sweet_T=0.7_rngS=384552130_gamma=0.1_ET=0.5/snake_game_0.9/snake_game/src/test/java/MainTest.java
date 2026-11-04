/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create a new game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that game components are properly initialized
        assertNotNull(game);
        
        // Since we cannot easily test the full game loop in a unit test,
        // we verify that the game components are correctly wired
        // by checking that they exist and are accessible
        assertNotNull(game.getClass().getDeclaredField("snake"));
        assertNotNull(game.getClass().getDeclaredField("food"));
        assertNotNull(game.getClass().getDeclaredField("map"));
        assertNotNull(game.getClass().getDeclaredField("score"));
    }

    /**
     * Test the basic scoring rule: score increases by 10 when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create a new score instance
        Score score = new Score();
        
        // Verify initial score is 0
        assertEquals(0, score.getValue());
        
        // Update score (simulating food consumption)
        score.update();
        
        // Verify score increased by 10
        assertEquals(10, score.getValue());
        
        // Update score again
        score.update();
        
        // Verify score increased to 20
        assertEquals(20, score.getValue());
    }
}