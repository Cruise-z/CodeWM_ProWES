import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: none required beyond the JVM; call Main.main with empty args {}
        // Calls: A01 = public static void main(String[] args) with args = new String[]{}
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Calls: A07 changeDirection(Main.Direction.LEFT); A08 move(); then A04 getHeadPosition(); A05 getScore(); A06 isGameOver(); A14 getSnakeLength()
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();
        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(0, score);
        assertFalse(gameOver);
        assertEquals(2, snakeLength);
        // Derivation: From A02, initial head=(2,2), direction=RIGHT, length=2; A07 ignores immediate reversal LEFT; A08 moves RIGHT to (3,2); no food or collision; score unchanged; length unchanged; game continues
    }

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
        assertEquals(new Main.Point(3, 2), headPosition);
        assertEquals(1, score);
        assertFalse(gameOver);
        assertEquals(3, snakeLength);
        // Derivation: From A02, initial head=(2,2), direction=RIGHT; setting food at (3,2) meets A09 preconditions; A08 moves RIGHT to (3,2), consumes food, increments score to 1, keeps tail to grow to length 3, and clears food; no collision so game continues
    }

    @Test
    public void testWallCollision() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Move snake to the edge of the grid
        for (int i = 0; i < 2; i++) {
            game.move(); // Moves RIGHT twice, head at (4,2)
        }
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // Attempt to move RIGHT again, which will cause a wall collision
        boolean gameOver = game.isGameOver();
        // Expected: isGameOver() returns true
        assertTrue(gameOver);
    }

    @Test
    public void testSelfCollision() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        // Move snake to create a self-collision scenario
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Moves DOWN, head at (3,3)
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Moves LEFT, head at (2,3)
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // Moves UP, head at (2,2)
        game.changeDirection(Main.Direction.RIGHT); // Change direction to RIGHT
        game.move(); // Moves RIGHT, head at (3,2)
        game.changeDirection(Main.Direction.DOWN); // Change direction to DOWN
        game.move(); // Moves DOWN, head at (3,3)
        game.changeDirection(Main.Direction.LEFT); // Change direction to LEFT
        game.move(); // Moves LEFT, head at (2,3)
        game.changeDirection(Main.Direction.UP); // Change direction to UP
        game.move(); // Moves UP, head at (2,2)
        boolean gameOver = game.isGameOver();
        // Expected: isGameOver() returns true
        assertTrue(gameOver);
    }
}