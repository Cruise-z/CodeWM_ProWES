import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Color;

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
        
        assertEquals(expectedHeadPosition.x, snakeGame.getHeadPosition().x, "Expected x coordinate of head");
        assertEquals(expectedHeadPosition.y, snakeGame.getHeadPosition().y, "Expected y coordinate of head");
        assertEquals(0, snakeGame.getScore(), "Expected score after one valid move with no food consumption");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(2, snakeGame.getSnakeLength(), "Expected snake length after one valid move with no food consumption");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        snakeGame.move();
        Main.Point expectedHeadPositionAfterMove = new Main.Point(3, 2);
        
        assertEquals(expectedHeadPositionAfterMove.x, snakeGame.getHeadPosition().x, "Expected x coordinate of head");
        assertEquals(expectedHeadPositionAfterMove.y, snakeGame.getHeadPosition().y, "Expected y coordinate of head");
        assertEquals(1, snakeGame.getScore(), "Expected score after one valid move with food consumption");
        assertFalse(snakeGame.isGameOver(), "Game should not be over");
        assertEquals(3, snakeGame.getSnakeLength(), "Expected snake length after one valid move with food consumption");
    }

}