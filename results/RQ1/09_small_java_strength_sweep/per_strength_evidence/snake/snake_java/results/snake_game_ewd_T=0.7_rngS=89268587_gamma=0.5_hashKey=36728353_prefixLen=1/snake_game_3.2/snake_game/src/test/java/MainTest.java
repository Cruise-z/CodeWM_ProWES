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
        // The entry point Main.main should run without errors
        Main.main(new String[]{});
        assertTrue(true, "Main.main should run without errors");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Ignored, since current direction is RIGHT
        snakeGame.move(); // Move RIGHT

        assertEquals(2, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
        assertEquals(0, snakeGame.getScore());

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2); // Place food at (3, 2)
        snakeGame.move(); // Move RIGHT into the food

        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
        assertEquals(1, snakeGame.getScore());

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(3, headPosition.getX());
        assertEquals(2, headPosition.getY());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        snakeGame.move(); // Move RIGHT
        snakeGame.move(); // Move RIGHT again

        snakeGame.changeDirection(Main.Direction.RIGHT); // Move RIGHT until hit the wall
        snakeGame.move(); // Move RIGHT into the wall
        snakeGame.move(); // Move RIGHT again (should still be game over)
        snakeGame.move(); // Move RIGHT again (should still be game over)

        assertTrue(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(4, headPosition.getX());
        assertEquals(2, headPosition.getY());
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        snakeGame.changeDirection(Main.Direction.LEFT); // Move LEFT to create a potential collision scenario
        snakeGame.move(); // Move LEFT
        snakeGame.move(); // Move LEFT again

        snakeGame.changeDirection(Main.Direction.UP); // Move UP
        snakeGame.move(); // Move UP

        snakeGame.changeDirection(Main.Direction.LEFT); // Move LEFT to collide with body
        snakeGame.move(); // Move LEFT (should collide with body)

        assertTrue(snakeGame.isGameOver());
        assertEquals(4, snakeGame.getSnakeLength());
        assertEquals(0, snakeGame.getScore());

        Main.Point headPosition = snakeGame.getHeadPosition();
        assertEquals(2, headPosition.getX());
        assertEquals(3, headPosition.getY());
    }
}