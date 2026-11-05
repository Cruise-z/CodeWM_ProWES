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
    public void testGameInitialization() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that Game components are properly initialized
        // Note: We cannot directly access private fields, but we can test behavior
        // This test mainly ensures no exceptions during construction
    }

    /**
     * Test the basic scoring rule.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Verify initial score is zero
        assertEquals(0, score.getValue(), "Initial score should be zero");
        
        // Update the score
        score.update();
        
        // Verify score incremented correctly
        assertEquals(1, score.getValue(), "Score should be 1 after one update");
        
        // Update again
        score.update();
        
        // Verify score incremented again
        assertEquals(2, score.getValue(), "Score should be 2 after two updates");
    }
}