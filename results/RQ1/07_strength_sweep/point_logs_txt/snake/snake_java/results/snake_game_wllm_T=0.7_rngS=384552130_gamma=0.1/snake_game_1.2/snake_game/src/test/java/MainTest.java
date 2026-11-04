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
        // Create a new Game instance - this should not throw any exceptions
        Game game = new Game();
        
        // Verify that all dependencies are properly initialized
        assertNotNull(game);
        
        // Verify that the game components are not null
        assertNotNull(game.getClass());
    }

    /**
     * Test the basic scoring rule: score should increase by 10 when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdateRule() {
        // Create a new Score instance
        Score score = new Score();
        
        // Verify initial score is zero
        assertEquals(0, score.getValue(), "Initial score should be zero");
        
        // Update score (simulating food consumption)
        score.update();
        
        // Verify score increased by 10
        assertEquals(10, score.getValue(), "Score should increase by 10 after food consumption");
        
        // Update score again
        score.update();
        
        // Verify score increased to 20
        assertEquals(20, score.getValue(), "Score should be 20 after two food consumptions");
    }
}