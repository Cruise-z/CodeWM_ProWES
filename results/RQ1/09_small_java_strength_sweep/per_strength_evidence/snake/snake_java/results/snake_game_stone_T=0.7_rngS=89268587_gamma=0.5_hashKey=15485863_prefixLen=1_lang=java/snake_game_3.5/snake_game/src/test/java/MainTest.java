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
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertEquals(false, snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertEquals(false, snakeGame.isGameOver());
    }

    @Test
    public void testIllegalFoodPlacement() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 5));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, -1));
        snakeGame.setFoodPosition(2, 2);
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2));
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move();
        snakeGame.move();
        snakeGame.setFoodPosition(4, 3);
        snakeGame.move();
        snakeGame.move();
        snakeGame.move(); // Head will collide into tail
        assertEquals(true, snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        snakeGame.move(); // Head will collide into wall
        assertEquals(true, snakeGame.isGameOver());
    }

    @Test
    public void testResetFunctionality() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move();
        snakeGame.reset();
        assertEquals(Main.Direction.RIGHT, snakeGame.direction);
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());
        assertEquals(false, snakeGame.isGameOver());
    }
}