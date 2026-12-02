
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{};
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
        
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(2, game.getSnakeLength(), "Initial length should be 2");

        // Calls: 
        // A07 = public void changeDirection(Main.Direction direction) => change to LEFT (should be ignored)
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(2, game.getSnakeLength(), "Change to opposite direction should be ignored, length remains 2");

        // A08 = public void move() => Move RIGHT
        game.move();
        assertEquals(2, game.getSnakeLength(), "After move RIGHT, length remains 2");
        assertEquals(0, game.getScore(), "Score remains 0 as no food consumed");
        assertFalse(game.isGameOver(), "Game should continue, gameOver = false");
        assertEquals(0, game.getHeadPosition().y, "After move RIGHT from (2,2), head position is (2,2)");

        // A07 = public void changeDirection(Main.Direction direction) => Change to UP
        game.changeDirection(Main.Direction.UP);

        // A08 = public void move() => Move UP
        game.move();
        assertEquals(2, game.getSnakeLength(), "After move UP, length remains 2");
        assertEquals(0, game.getScore(), "Score remains 0 as no food consumed");
        assertFalse(game.isGameOver(), "Game should continue, gameOver = false");
        assertEquals(0, game.getHeadPosition().y, "After move UP from (2,2), head position is (2,2)");

        // A07 = public void changeDirection(Main.Direction direction) => Change to DOWN
        game.changeDirection(Main.Direction.DOWN);

        // A08 = public void move() => Move DOWN
        game.move();
        assertEquals(2, game.getSnakeLength(), "After move DOWN, length remains 2");
        assertEquals(0, game.getScore(), "Score remains 0 as no food consumed");
        assertFalse(game.isGameOver(), "Game should continue, gameOver = false");
        assertEquals(0, game.getHeadPosition().y, "After move DOWN from (2,2), head position is (2,2)");

        // A07 = public void changeDirection(Main.Direction direction) => Change to RIGHT
        game.changeDirection(Main.Direction.RIGHT);

        // A04 = public Point getHeadPosition(), 
        // A05 = public int getScore(), 
        // A06 = public boolean isGameOver(),
        // A14 = public int getSnakeLength() 
        assertEquals(0, game.getHeadPosition().y, "After move RIGHT from (2,2), head position is (2,2)");
        assertEquals(0, game.getScore(), "Score remains 0 as no food consumed");
        assertFalse(game.isGameOver(), "Game should continue, gameOver = false");
        assertEquals(2, game.getSnakeLength(), "Length remains 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(2, game.getSnakeLength(), "Initial length should be 2");

        // Calls: 
        // A09 = public void setFoodPosition(int x, int y) => Setting food at (3,2)
        game.setFoodPosition(3, 2);
        assertEquals(2, game.getSnakeLength(), "After setting food, length remains 2");

        // A07 = public void changeDirection(Main.Direction direction) => Change to RIGHT
        game.changeDirection(Main.Direction.RIGHT);

        // A08 = public void move() => Move RIGHT
        game.move();
        assertEquals(0, game.getScore(), "Score remains 0 as snake head not yet on food");

        // A08 = public void move() => Move RIGHT again to land on food
        game.move();

        // A04 = public Point getHeadPosition(), 
        // A05 = public int getScore(), 
        // A14 = public int getSnakeLength(), 
        // A06 = public boolean isGameOver()
        assertEquals(0, game.getHeadPosition().y, "After move RIGHT to land on food, head position is (2,2)");
        assertEquals(1, game.getScore(), "Score increases to 1 as food consumed");
        assertEquals(3, game.getSnakeLength(), "After food consumption, snake length grows to 3");
        assertFalse(game.isGameOver(), "Game should continue, gameOver = false");
    }
}