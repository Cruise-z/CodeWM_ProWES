import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Deque;
import java.util.LinkedList;

public class MainTest {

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
        
        assertEquals(expectedHeadPosition, snakeGame.getHeadPosition(), "After move(), head should be at (3,2)");
        assertEquals(0, snakeGame.getScore(), "Score should remain 0 after invalid move reversal");
        assertEquals(false, snakeGame.isGameOver(), "Game should not be over after valid move");
        assertEquals(2, snakeGame.getSnakeLength(), "Snake length should remain 2 after invalid move reversal");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        
        Main.Point expectedHeadPosition = new Main.Point(3, 2);
        
        assertEquals(expectedHeadPosition, snakeGame.getHeadPosition(), "After move(), head should be on food at (3,2)");
        assertEquals(1, snakeGame.getScore(), "Score should increase to 1 after eating food");
        assertEquals(3, snakeGame.getSnakeLength(), "Snake length should increase to 3 after eating food");
        assertEquals(false, snakeGame.isGameOver(), "Game should not be over after eating food");
    }
}