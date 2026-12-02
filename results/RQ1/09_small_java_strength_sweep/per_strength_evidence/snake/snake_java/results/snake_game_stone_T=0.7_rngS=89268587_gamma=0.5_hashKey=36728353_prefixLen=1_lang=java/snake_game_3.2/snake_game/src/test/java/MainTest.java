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

        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(0, snakeGame.getScore(), "Score should be 0");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Food at (3,2)
        snakeGame.move(); // Move to (3,2), eat food
        Main.Point headPosition = snakeGame.getHeadPosition();

        assertEquals(new Main.Point(3, 2), headPosition, "Head position should be (3,2)");
        assertEquals(1, snakeGame.getScore(), "Score should be 1");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should be 3");
    }

    @Test
    public void testWallCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        for (int i = 0; i < 4; i++) {
            snakeGame.move(); // Move to (5,2) which is out of bounds
        }

        assertTrue(snakeGame.isGameOver(), "Game should be over due to wall collision");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
    }

    @Test
    public void testSelfCollision() {
        snakeGame.changeDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move to (3,2)
        snakeGame.changeDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move to (3,3)
        snakeGame.changeDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move to (2,3)
        snakeGame.changeDirection(Main.Direction.UP);
        snakeGame.move(); // Move to (2,2) collides with tail

        assertTrue(snakeGame.isGameOver(), "Game should be over due to self collision");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2");
    }
}