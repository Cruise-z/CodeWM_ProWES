// This class contains JUnit tests for the SnakeGame functionality.
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.SnakeGame snakeGame;
    
    // Initialize a fresh SnakeGame instance before each test method runs
    @BeforeEach
    public void setup() {
        snakeGame = new Main.SnakeGame(5, 5);    
    }

    // Test the main method to ensure it runs correctly without side effects
    @Test
    public void testMainEntrypoint() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
        // The test will pass as long as the main method completes execution without exceptions
        assertSame(false, snakeGame.isGameOver());  // Main does not modify persistent global state
        assertEquals(2, snakeGame.getSnakeLength());  // Initial snake length should be 2
        assertEquals(new Main.Point(2, 2), snakeGame.getHeadPosition());  // Initial snake head position is (2, 2)
    }

    // Test the direction reversal logic
    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Initial move towards RIGHT from initial (2,2) to (3,2)

        snakeGame.changeDirection(Main.Direction.LEFT);   // Attempting immediate LEFT, ignored
        snakeGame.move(); // Move RIGHT from initial (2,2), now (3,2), second call goes (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(2, snakeGame.getSnakeLength());  // Direction did not reverse, length should be 2
        assertEquals(0, snakeGame.getScore());  // Score did not increase as there was no food
        assertFalse(snakeGame.isGameOver());  // Game did not over due to collision 
        assertTrue(snakeGame.getHeadPosition().equals(new Main.Point(4, 2)));
        assertEquals(snakeGame.getScore(), 0, "Expected score to be 0");
    }

    // Test the food consumption and growth mechanism  
    @Test 
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);   // Place food ahead at (4,2)

        snakeGame.move(); // Initial move towards RIGHT from initial (2,2), now (3,2), second call goes (4,2), now snake is (2 segments) at (2,2), (3,2), (4,2), ate food
        snakeGame.move(); // Move RIGHT again from food location (now 3, segments) at (2,2), now (3,2), now (4,2), now (5,2)

        assertEquals(new Main.Point(5, 2), snakeGame.getHeadPosition());
        assertEquals(snakeGame.getScore(), 1);   // Score incremented to 1 by consuming food
        assertEquals(snakeGame.getSnakeLength(), 3, "Expected蛇length to be 3");  // Snake should grow to size 3
        assertFalse(snakeGame.isGameOver());  // Moving further into wall not yet considered 
        assertTrue(snakeGame.getHeadPosition().equals(new Main.Point(5, 2)));
        assertEquals(snakeGame.getScore(), 1);
    }

    // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assertSame(E expected, E actual) {
    	if (!expected.equals(actual)) {
                throw new IllegalStateException("Failed Assertion : Expected " + expected + ", got " + actual);
          }
     }
  
  // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assertFalse(E expected) {
    	if (!(Boolean)(expected.equals(false))) {
                throw new IllegalStateException("Failed Assertion : Expected false, got " + Boolean.parseBoolean(expected.toString()));
        } 
  }

    // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assertTrue(E expected) {
    	if (!(Boolean)(expected.equals(true))) {
                throw new IllegalStateException("Failed Assertion : Expected false, got " + Boolean.parseBoolean(expected.toString()));
        } 
  }

    // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assertEquals(E expected, E actual) {
    	if (!expected.equals(actual)) {
                throw new IllegalStateException("Failed Assertion : Expected " + expected + ", got " + actual);
          }
     }
  
  // Utility function to simplify testing and readability in main method (assert statements)
    public static <E> void assertDoesNotThrow(E expected) {
    	if (!Objects.isNull(expected)) {
                throw new IllegalStateException("Failed Assertion : Expected no Exception, threw " + String.format("%d", (expected.hashCode())));
          }
     }
}
// EOF src/test/java/MainTest.java