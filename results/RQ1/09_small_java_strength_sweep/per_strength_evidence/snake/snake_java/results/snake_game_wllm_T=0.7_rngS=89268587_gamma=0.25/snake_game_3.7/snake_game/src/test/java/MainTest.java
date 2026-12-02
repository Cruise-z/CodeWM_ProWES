
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects.
        // No assertions needed as the main method has no visible effect and does not return anything.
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
        // Initial head=(2,2), direction=RIGHT, length=2
        snakeGame.changeDirection(Main.Direction.LEFT); // A07: Ignored immediate reversal LEFT
        snakeGame.move(); // A08: Moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged
        Main.Point headPosition = snakeGame.getHeadPosition(); // A04
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(0, snakeGame.getScore()); // A05
        assertFalse(snakeGame.isGameOver()); // A06
        assertEquals(2, snakeGame.getSnakeLength()); // A14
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
        // Place food at (3,2)
        snakeGame.setFoodPosition(3, 2); // A09
        // After one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false
        snakeGame.changeDirection(Main.Direction.RIGHT); // A07
        snakeGame.move(); // A08
        Main.Point headPosition = snakeGame.getHeadPosition(); // A04
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        assertEquals(1, snakeGame.getScore()); // A05
        assertFalse(snakeGame.isGameOver()); // A06
        assertEquals(3, snakeGame.getSnakeLength()); // A14
    }
}