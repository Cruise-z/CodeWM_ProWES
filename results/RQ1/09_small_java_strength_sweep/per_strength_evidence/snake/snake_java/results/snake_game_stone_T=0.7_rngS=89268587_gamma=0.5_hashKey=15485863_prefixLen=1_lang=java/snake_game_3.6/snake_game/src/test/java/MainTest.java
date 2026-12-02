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
    public void testIllegalFoodPlacement() {
        Exception illegalArgumentException = assertThrows(IllegalArgumentException.class, 
            () -> snakeGame.setFoodPosition(-1, 0));
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, 
            () -> snakeGame.setFoodPosition(6, 0));
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, 
            () -> snakeGame.setFoodPosition(0, -1));
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, 
            () -> snakeGame.setFoodPosition(0, 6));
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");

        illegalArgumentException = assertThrows(IllegalArgumentException.class, 
            () -> snakeGame.setFoodPosition(2, 2));
        assertEquals(illegalArgumentException.getMessage(), "Invalid food position");
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move to (4,2)
        snakeGame.move(); // Move to (5,2), game over
        assertEquals(snakeGame.getHeadPosition().x, 5, "Head should be at x=5 before game over");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 before game over");
        assertEquals(snakeGame.getScore(), 1, "Score should be 1 before game over");
        assertEquals(snakeGame.getSnakeLength(), 3, "Snake length should be 3 before game over");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after wall collision");
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (2,3)
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,3)
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3,4)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,4)
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2,3)
        snakeGame.move(); // Move to (2,2), self collision
        assertEquals(snakeGame.getHeadPosition().x, 2, "Head should be at x=2 before game over");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Head should be at y=2 before game over");
        assertEquals(snakeGame.getScore(), 0, "Score should be 0 before game over");
        assertEquals(snakeGame.getSnakeLength(), 2, "Snake length should be 2 before game over");
        assertEquals(snakeGame.isGameOver(), true, "Game should be over after self collision");
    }
}