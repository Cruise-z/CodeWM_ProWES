import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;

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
        
        assertEquals(new Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        
        assertEquals(new Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getSnakeLength());
    }
}