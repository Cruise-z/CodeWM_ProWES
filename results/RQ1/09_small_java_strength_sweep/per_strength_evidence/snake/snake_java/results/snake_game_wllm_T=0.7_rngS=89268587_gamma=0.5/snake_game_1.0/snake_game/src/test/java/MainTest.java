import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A07 = public void changeDirection(Main.Direction direction)
        game.changeDirection(Main.Direction.LEFT); // Ignored as it's the opposite of the initial RIGHT
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        // A05 = public int getScore()
        assertEquals(0, game.getScore());
        // A06 = public boolean isGameOver()
        assertFalse(game.isGameOver());
        // A14 = public int getSnakeLength()
        assertEquals(2, game.getSnakeLength());
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // A09 = public void setFoodPosition(int x, int y)
        game.setFoodPosition(3, 2);
        // A08 = public void move()
        game.move();
        // A04 = public Main.Point getHeadPosition()
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        // A05 = public int getScore()
        assertEquals(1, game.getScore());
        // A14 = public int getSnakeLength()
        assertEquals(3, game.getSnakeLength());
        // A06 = public boolean isGameOver()
        assertFalse(game.isGameOver());
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    }
}