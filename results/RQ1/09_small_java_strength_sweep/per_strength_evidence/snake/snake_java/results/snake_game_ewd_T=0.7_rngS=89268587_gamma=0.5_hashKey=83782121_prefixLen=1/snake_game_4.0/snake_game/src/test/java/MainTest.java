import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Objects;

class MainTest {

    @Test
    public void testMainEntrypoint() {
        Main.main(new String[]{});
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.changeDirection(Main.Direction.LEFT); // Should be ignored
        snakeGame.move();
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        assertEquals(expectedHeadPosition, snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MainTest that = (MainTest) o;
        return Objects.equals(snakeGame, that.snakeGame);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snakeGame);
    }

    private Main.SnakeGame snakeGame;
}