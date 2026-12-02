
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        // Fixture: none required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{}
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects

        // Call the main method
        Main.main(new String[]{});

        // Since there is no external IO or return value, we just assert that no exceptions were thrown
        assertTrue(true, "Main.main should complete without throwing exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()
        // Fixture: new Main.SnakeGame(5, 5)
        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues

        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Change direction to LEFT, which should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction, "Direction should remain RIGHT after attempting to change to LEFT");

        // Move the snake
        game.move();

        // Verify the state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head position should be (3, 2) after moving RIGHT");
        assertEquals(0, game.getScore(), "Score should be 0 after moving RIGHT without eating food");
        assertFalse(game.isGameOver(), "Game should not be over after moving RIGHT");
        assertEquals(2, game.getSnakeLength(), "Snake length should be 2 after moving RIGHT without eating food");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()
        // Fixture: new Main.SnakeGame(5, 5)
        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues

        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Set food position at (3, 2)
        game.setFoodPosition(3, 2);

        // Move the snake to the food position
        game.move();

        // Verify the state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head position should be (3, 2) after moving RIGHT onto food");
        assertEquals(1, game.getScore(), "Score should be 1 after moving RIGHT onto food");
        assertFalse(game.isGameOver(), "Game should not be over after moving RIGHT onto food");
        assertEquals(3, game.getSnakeLength(), "Snake length should be 3 after moving RIGHT onto food");
    }
}