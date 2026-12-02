import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

## src/test/java/MainTest.java
public class MainTest {

    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setUp() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw any exceptions: " + e.getMessage());
        }
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT); // No-op since it's opposite to current direction
        snakeGame.move(); // Move to (1, 0)

        assertTrue(snakeGame.isGameOver() == false, "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain at 2");
        assertEquals(0, snakeGame.getScore(), "Score should remain at 0");
        assertFalse(snakeGame.isGameOver(), "Game should be ongoing");
        assertEquals(2, snakeGame.getBody().size(), "Snake body should have 2 elements");
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(2, snakeGame.getHeadPosition().y);
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (1, 0)
        snakeGame.move(); // Move to (1, 0)

        assertTrue(snakeGame.isGameOver() == false, "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should be 3 after consuming food");
        assertEquals(2, snakeGame.getHeadPosition().x);
        assertEquals(3, snakeGame.getHeadPosition().y);
    }

    private Deque<Main.Point> getBody() {
        return new ArrayDeque<>(snakeGame.body);
    }
}