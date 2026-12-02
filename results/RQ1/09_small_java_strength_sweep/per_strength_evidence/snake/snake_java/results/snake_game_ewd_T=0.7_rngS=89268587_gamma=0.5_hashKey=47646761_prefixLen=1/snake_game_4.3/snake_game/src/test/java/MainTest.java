
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main throws an exception: " + e.getMessage());
        }
        
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: 
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int length = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition, "After move RIGHT from initial RIGHT direction with ignored LEFT request, head position should be (3, 2)");
        assertEquals(0, score, "Score should remain 0 after move RIGHT from initial RIGHT direction with ignored LEFT request");
        assertFalse(gameOver, "Game should continue after move RIGHT from initial RIGHT direction with ignored LEFT request");
        assertEquals(2, length, "Snake length should be 2 after move RIGHT from initial RIGHT direction with ignored LEFT request");

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(4, 2);  // Setting food position to (4, 2)

        // Calls: 
        game.move();
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int length = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(4, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(4, 2), headPosition, "After move RIGHT onto food, head position should be (4, 2)");
        assertEquals(1, score, "Score should be 1 after move RIGHT onto food, indicating one food has been eaten");
        assertFalse(gameOver, "Game should continue after move RIGHT onto food, indicating no collision");
        assertEquals(3, length, "Snake length should be 3 after move RIGHT onto food, indicating one segment growth");

        // Derivation: 
        // From A02, initial head=(2,2), direction=RIGHT; setting food at (4,2) meets A09 preconditions; A08 moves RIGHT to (4,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    }
}