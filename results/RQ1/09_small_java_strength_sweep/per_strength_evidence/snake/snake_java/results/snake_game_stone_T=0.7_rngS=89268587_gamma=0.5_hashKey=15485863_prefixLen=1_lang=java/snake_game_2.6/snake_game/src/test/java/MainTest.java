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
        snakeGame.move(); // Move RIGHT from initial position (2,2) to (3,2)
        snakeGame.changeDirection(Main.Direction.LEFT); // Attempt to change direction to LEFT
        snakeGame.move(); // Move RIGHT again from (3,2) to (4,2)

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial position (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2) and consume food

        assertEquals(new Main.Point(4, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testWallCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial position (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2) and consume food
        snakeGame.move(); // Move RIGHT from (4,2) to (5,2) which is out of bounds

        assertTrue(snakeGame.isGameOver());
    }

    @Test
    public void testSelfCollision() {
        snakeGame.setFoodPosition(4, 2);
        snakeGame.move(); // Move RIGHT from initial position (2,2) to (3,2)
        snakeGame.move(); // Move RIGHT from (3,2) to (4,2) and consume food
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN from (4,2) to (4,3)
        snakeGame.move(); // Move DOWN from (4,3) to (4,4)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move LEFT from (4,4) to (3,4)
        snakeGame.move(); // Move LEFT from (3,4) to (2,4)
        snakeGame.move(); // Move LEFT from (2,4) to (1,4)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move UP from (1,4) to (1,3)
        snakeGame.move(); // Move UP from (1,3) to (1,2)
        snakeGame.move(); // Move UP from (1,2) to (1,1)
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT from (1,1) to (2,1)
        snakeGame.move(); // Move RIGHT from (2,1) to (3,1)
        snakeGame.move(); // Move RIGHT from (3,1) to (4,1)
        snakeGame.move(); // Move RIGHT from (4,1) to (2,1) which causes self-collision

        assertTrue(snakeGame.isGameOver());
    }
}