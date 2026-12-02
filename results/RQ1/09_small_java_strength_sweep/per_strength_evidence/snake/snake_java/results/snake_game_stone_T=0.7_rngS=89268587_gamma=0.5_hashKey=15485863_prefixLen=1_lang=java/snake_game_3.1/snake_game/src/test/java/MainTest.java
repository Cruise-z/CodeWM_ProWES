import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // This test is a bit trivial as the main method doesn't return anything
        // and we are only ensuring it runs without exceptions.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.LEFT); // This should be ignored
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3,2)
        snakeGame.move(); // Move RIGHT from initial (2,2) to (3,2) and consume food
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}