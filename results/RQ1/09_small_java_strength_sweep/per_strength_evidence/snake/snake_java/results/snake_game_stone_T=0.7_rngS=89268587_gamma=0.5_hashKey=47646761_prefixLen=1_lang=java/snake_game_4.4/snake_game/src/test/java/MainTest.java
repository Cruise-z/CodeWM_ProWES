import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None required beyond the JVM; call Main.main with empty args {}
        Exception exception = null;
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            exception = e;
        }

        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state modified
        assertNull(exception, "Main.main did not throw any exceptions");
        // Note: As there is no external observable effect, this test primarily ensures no exception is thrown.
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: changeDirection(Direction.LEFT); move(); then getHeadPosition(), getScore(), isGameOver(), getSnakeLength()
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 0; isGameOver() returns false; getSnakeLength() returns 2
        assertEquals(new Main.Point(3, 2), headPosition, "After move() head position should be (3, 2)");
        assertEquals(0, score, "Score should be 0 as no food consumed");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should be 2 as no food consumed");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Calls: setFoodPosition(3, 2); move(); then getHeadPosition(), getScore(), getSnakeLength(), isGameOver()
        game.setFoodPosition(3, 2);
        game.move();
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() returns new Main.Point(3, 2); getScore() returns 1; getSnakeLength() returns 3; isGameOver() returns false
        assertEquals(new Main.Point(3, 2), headPosition, "After move() head position should be (3, 2) as it lands on food");
        assertEquals(1, score, "Score should be 1 as food consumed");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(3, snakeLength, "Snake length should be 3 as it grew upon food consumption");
    }

    @Test
    public void testWallCollision() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);

        // Move the snake towards the border to create wall collision
        for (int i = 0; i < 5; i++) {
            game.changeDirection(Main.Direction.LEFT);
            game.move();
        }

        // Calls: After reaching the border, getHeadPosition(), getScore(), isGameOver(), getSnakeLength()
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() should still be the border position; getScore() should be 0; isGameOver() should be true; getSnakeLength() should be 2
        assertEquals(new Main.Point(0, 2), headPosition, "After wall collision, head position should still be the border position");
        assertEquals(0, score, "Score should be 0 as no food consumed");
        assertTrue(gameOver, "Game should be over due to wall collision");
        assertEquals(2, snakeLength, "Snake length should be 2 as it didn't grow due to collision");
    }

    @Test
    public void testSelfCollision() {
        // Fixture: new Main.SnakeGame(4, 5)
        Main.SnakeGame game = new Main.SnakeGame(4, 5);

        // Move the snake towards itself to create self collision
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.changeDirection(Main.Direction.UP);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        game.changeDirection(Main.Direction.UP);  // Move upwards
        game.move();
        game.changeDirection(Main.Direction.LEFT);  // Move to create collision
        game.move();

        // Calls: After creating a loop, getHeadPosition(), getScore(), isGameOver(), getSnakeLength()
        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        // Expected: getHeadPosition() should still be the looping position; getScore() should be 0; isGameOver() should be true; getSnakeLength() should be 5
        assertEquals(new Main.Point(0, 1), headPosition, "After self collision, head position should still be the looping position");
        assertEquals(0, score, "Score should be 0 as no food consumed");
        assertTrue(gameOver, "Game should be over due to self collision");
        assertEquals(4, snakeLength, "Snake length should be 4 after self collision");
    }
}