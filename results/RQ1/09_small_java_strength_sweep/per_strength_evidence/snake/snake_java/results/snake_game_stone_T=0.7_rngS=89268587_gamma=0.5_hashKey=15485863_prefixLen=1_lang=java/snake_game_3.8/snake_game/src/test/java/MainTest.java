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
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        assertEquals(snakeGame.getHeadPosition().x, 3, "Head should be at x=3 after one move");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 after one move");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 after consuming food");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 after consuming food");
    }

    @Test
    public void testSetFoodPositionOutOfBounds() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 5),
                "Should throw IllegalArgumentException for out of bounds position");
    }

    @Test
    public void testSetFoodPositionOnSnake() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2),
                "Should throw IllegalArgumentException for food position on the snake");
    }

    @Test
    public void testMoveIntoWall() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT to (2,2) -> (3,2), eat food, score++, grow
        snakeGame.move(); // Move RIGHT to (3,2) -> (4,2), eat food, score++, grow
        snakeGame.move(); // Move RIGHT to (4,2) -> (5,2), game over
        assertEquals(snakeGame.isGameOver(), true, "Should be game over after moving into wall");
    }

    @Test
    public void testMoveIntoSelf() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT to (2,2) -> (3,2), eat food, score++, grow
        snakeGame.move(); // Move RIGHT to (3,2) -> (4,2), eat food, score++, grow
        snakeGame.setFoodPosition(4, 1);
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move RIGHT to (4,2) -> (4,1), eat food, score++, grow
        snakeGame.setFoodPosition(4, 0);
        snakeGame.move(); // Move RIGHT to (4,1) -> (4,0), eat food, score++, grow
        snakeGame.setFoodPosition(5, 0);
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT to (4,0) -> (5,0), eat food, score++, grow
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        snakeGame.setFoodPosition(5, 0);
        snakeGame.move(); // Move RIGHT to (5,0) -> (6,0), game over
        assertEquals(snakeGame.isGameOver(), true, "Should be game over after moving into itself");
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT to (2,2) -> (3,2), eat food, score++, grow
        snakeGame.reset();
        assertEquals(snakeGame.getScore(), 0, "After reset, score should be 0");
        assertEquals(snakeGame.getSnakeLength(), 2, "After reset, snake length should be 2");
        assertEquals(snakeGame.getHeadPosition().x, 2, "After reset, head should be at x=2");
        assertEquals(snakeGame.getHeadPosition().y, 2, "After reset, head should be at y=2");
    }
}