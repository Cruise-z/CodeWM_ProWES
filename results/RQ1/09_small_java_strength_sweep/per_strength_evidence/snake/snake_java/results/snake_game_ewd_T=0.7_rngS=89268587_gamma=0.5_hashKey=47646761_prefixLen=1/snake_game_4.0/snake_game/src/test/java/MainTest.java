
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

        // Calls: 
        // A07 = public void changeDirection(Main.Direction direction) (direction = Main.Direction.LEFT);
        game.changeDirection(Main.Direction.LEFT);
        // A08 = public void move()
        game.move();
        // A04 = public Point getHeadPosition(), 
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore();
        int score = game.getScore();
        // A06 = public boolean isGameOver();
        boolean isGameOver = game.isGameOver();
        // A14 = public int getSnakeLength();
        int snakeLength = game.getSnakeLength();

        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        assertEquals(new Main.Point(3, 2), headPosition);
        // getScore() returns 0;
        assertEquals(0, score);
        // isGameOver() returns false;
        assertFalse(isGameOver);
        // getSnakeLength() returns 2
        assertEquals(2, snakeLength);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: 
        // A09 = public void setFoodPosition(int x, int y) (x = 3, y = 2);
        game.setFoodPosition(3, 2);
        // A08 = public void move()
        game.move();
        // A04 = public Point getHeadPosition(), 
        Main.Point headPosition = game.getHeadPosition();
        // A05 = public int getScore();
        int score = game.getScore();
        // A14 = public int getSnakeLength();
        int snakeLength = game.getSnakeLength();
        // A06 = public boolean isGameOver();
        boolean isGameOver = game.isGameOver();

        // Expected: 
        // getHeadPosition() returns new Main.Point(3, 2);
        assertEquals(new Main.Point(3, 2), headPosition);
        // getScore() returns 1;
        assertEquals(1, score);
        // getSnakeLength() returns 3;
        assertEquals(3, snakeLength);
        // isGameOver() returns false;
        assertFalse(isGameOver);
    }
}