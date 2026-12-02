import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The entry point Main.main should return normally without side effects
        Main.main(new String[]{});
        // No assertion needed as the test passes if the method returns without error
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, direction stays RIGHT
        snakeGame.move(); // Move to (3,2)

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x, "Head x-coordinate should be 3 after moving RIGHT");
        assertEquals(2, headPosition.y, "Head y-coordinate should be 2 after moving RIGHT");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move to (3,2) and consume food

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.x, "Head x-coordinate should be 3 after moving RIGHT and consuming food");
        assertEquals(2, headPosition.y, "Head y-coordinate should be 2 after moving RIGHT and consuming food");
        assertEquals(1, snakeGame.getScore(), "Score should be 1 after consuming food");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should be 3 after consuming food");
    }
}