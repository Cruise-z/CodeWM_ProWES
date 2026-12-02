import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test method: testMainEntrypoint
    // API declarations: A01 = public static void main(String[] args)
    // Expected: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{}
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
        Main.main(new String[]{});
        // No assertion needed as the method should simply run without exceptions
    }

    // Test method: testDirectionReversalIgnored
    // API declarations: A02 = public SnakeGame(int width, int height)<br>A07 = public void changeDirection(Main.Direction direction)<br>A08 = public void move()<br>A04 = public Main.Point getHeadPosition()<br>A05 = public int getScore()<br>A06 = public boolean isGameOver()<br>A14 = public int getSnakeLength()
    // Expected: From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5×5 grid, score=0, gameOver=false, length=2.
    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
    }

    // Test method: testFoodConsumptionAndGrowth
    // API declarations: A02 = public SnakeGame(int width, int height)<br>A09 = public void setFoodPosition(int x, int y)<br>A08 = public void move()<br>A04 = public Main.Point getHeadPosition()<br>A05 = public int getScore()<br>A14 = public int getSnakeLength()<br>A06 = public boolean isGameOver()
    // Expected: With food at (3,2) on a 5×5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
        game.setFoodPosition(3, 2);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertEquals(3, snakeLength);
        assertFalse(gameOver);
    }
}