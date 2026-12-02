import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The main method should run without exceptions, side effects, or leaving any state.
        Main.main(new String[]{});
        assertEquals(snakeGame.getScore(), 0, "After main, score should be 0");
        assertEquals(snakeGame.getSnakeLength(), 2, "After main, snake length should be 2");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move();
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head should be at x=3 after one move");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after one move");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after one valid move");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2 after one valid move");
        assertEquals(snakeGame.isGameOver(), false, "Game should not be over after one valid move");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move();
        assertEquals(snakeGame.getHeadPosition().x, 4, "Head should be at x=4 after consuming food");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after consuming food");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 after consuming food");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
        assertEquals(snakeGame.isGameOver(), false, "Game should not be over after consuming food");
    }

    @Test
    public void testSetFoodPosition() {
        snakeGame.setFoodPosition(4, 2);
        assertEquals(snakeGame.getFood().x, 4, "Food should be at x=4 after setting");
        assertEquals(snakeGame.getFood().y, 2, "Food should be at y=2 after setting");

        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 2), "Should throw IllegalArgumentException for out of bound food position");
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2), "Should throw IllegalArgumentException for food position occupied by snake");
    }

    @Test
    public void testMoveWithSelfCollision() {
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move();
        snakeGame.move();
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.move();
        snakeGame.move();
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move();
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.move();
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2 before self collision");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 before self collision");
        assertEquals(snakeGame.getHeadPosition().x, 2, "Head should be at x=2 before self collision");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 before self collision");

        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move();
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2 after self collision");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 after self collision");
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head should be at x=3 after self collision");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after self collision");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after self collision");
    }

    private Main.Point getFood() {
        return snakeGame.food;
    }
}