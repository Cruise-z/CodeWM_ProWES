
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main returns normally without side effects, does no external IO, and leaves no persistent global state.
        // No assertions needed to check for normal return or side effect as long as the test runs without exceptions.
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

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Initial direction is RIGHT by default from A02
        // Trying to change direction to opposite LEFT
        snakeGame.changeDirection(Main.Direction.LEFT);
        // Direction is expected to remain RIGHT and change is ignored from contract
        // Moving snake should result in moving to right instead of left
        snakeGame.move();
        
        // Verify results
        Main.Point currentHead = snakeGame.getHeadPosition();
        assertEquals(3, currentHead.x); // snake started at x=2, moved to 3 in right direction
        assertEquals(2, currentHead.y); // snake started at y=2, remains at y=2
        assertEquals(0, snakeGame.getScore(), "score should remain 0");
        assertFalse(snakeGame.isGameOver(), "game should continue, game over should be false");
        assertEquals(2, snakeGame.getSnakeLength(), "snake length remains 2, no food was found");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        // Place food at a known safe spot (x, y) = (3,2)
        snakeGame.setFoodPosition(3, 2);
        // Current head position should be (2,2); snake moves right in first move and finds food at (3,2)
        snakeGame.move();
        
        // Verify results
        Main.Point currentHead = snakeGame.getHeadPosition();
        assertEquals(3, currentHead.x); // snake moved to 3 in right direction
        assertEquals(2, currentHead.y); // snake moved to 2, which is position of the food
        assertEquals(1, snakeGame.getScore(), "score should increase by 1 after eating food");
        assertFalse(snakeGame.isGameOver(), "after finding food at the edge, game continues");
        assertEquals(3, snakeGame.getSnakeLength(), "snake length must grow from default 2 to 3");
    }
}