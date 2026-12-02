import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Test method | API declarations | Expected
    // testMainEntrypoint | A01 = public static void main(String[] args) | Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
    // testDirectionReversalIgnored | A02 = public SnakeGame(int width, int height)<br>A07 = public void changeDirection(Main.Direction direction)<br>A08 = public void move()<br>A04 = public Main.Point getHeadPosition()<br>A05 = public int getScore()<br>A06 = public boolean isGameOver()<br>A14 = public int getSnakeLength() | From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5×5 grid, score=0, gameOver=false, length=2.
    // testFoodConsumptionAndGrowth | A02 = public SnakeGame(int width, int height)<br>A09 = public void setFoodPosition(int x, int y)<br>A08 = public void move()<br>A04 = public Main.Point getHeadPosition()<br>A05 = public int getScore()<br>A14 = public int getSnakeLength()<br>A06 = public boolean isGameOver() | With food at (3,2) on a 5×5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.

    // Executable Test Vector: testMainEntrypoint
    // 1. Fixture: none required beyond the JVM; call Main.main with empty args {}
    // 2. Calls: A01 = public static void main(String[] args) with args = new String[]{}
    // 3. Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
    // 4. Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    @Test
    void testMainEntrypoint() {
        // Call the main method with no arguments
        Main.main(new String[]{});
        // Since the main method is deterministic and should not throw exceptions, we just assert it doesn't throw
        assertTrue(true, "Main.main should execute without throwing an exception.");
    }

    // Executable Test Vector: testDirectionReversalIgnored
    // 1. Fixture: new Main.SnakeGame(5, 5)
    // 2. Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
    // 3. Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
    // 4. Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    @Test
    void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT); // This should be ignored
        game.move(); // Moves right from (2,2) to (3,2)

        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head should be at (3,2)");
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2");
    }

    // Executable Test Vector: testFoodConsumptionAndGrowth
    // 1. Fixture: new Main.SnakeGame(5, 5)
    // 2. Calls: A09 setFoodPosition(3, 2); A08 move(); then A04 getHeadPosition(); A05 getScore(); A14 getSnakeLength(); A06 isGameOver()
    // 3. Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
    // 4. Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    @Test
    void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move(); // Moves right from (2,2) to (3,2) and consumes food

        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "Head should be at (3,2)");
        assertEquals(1, game.getScore(), "Score should be incremented to 1");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should grow to 3");
    }
}