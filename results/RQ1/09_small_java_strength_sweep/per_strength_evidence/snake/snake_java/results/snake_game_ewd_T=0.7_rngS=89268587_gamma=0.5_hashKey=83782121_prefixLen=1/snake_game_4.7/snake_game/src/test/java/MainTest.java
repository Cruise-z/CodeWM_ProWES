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
        
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.changeDirection(Main.SnakeGame.Direction.LEFT); // No-op
        
        snakeGame.move();
        
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(0, snakeGame.getScore());
        assertFalse(snakeGame.isGameOver());
        assertEquals(2, snakeGame.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        
        assertEquals(new Main.Point(3, 2), snakeGame.getHeadPosition());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
        assertFalse(snakeGame.isGameOver());
    }

    @Test
    public void testWallCollision() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.changeDirection(Main.SnakeGame.Direction.RIGHT);
        
        snakeGame.move();
        snakeGame.move();
        snakeGame.move();
        
        assertTrue(snakeGame.isGameOver());
        assertEquals(1, snakeGame.getScore());
        assertEquals(3, snakeGame.getSnakeLength());
    }

    @Test
    public void testSelfCollision() {
        Main.SnakeGame snakeGame = new Main.SnakeGame(5, 5);
        
        snakeGame.setFoodPosition(3, 2);
        
        snakeGame.move();
        snakeGame.setFoodPosition(2, 2);
        
        snakeGame.move();
        snakeGame.setFoodPosition(1, 2);
        
        snakeGame.move();
        snakeGame.setFoodPosition(3, 1);
        
        snakeGame.changeDirection(Main.SnakeGame.Direction.DOWN);
        
        snakeGame.move();
        snakeGame.move();
        
        assertTrue(snakeGame.isGameOver());
        assertEquals(3, snakeGame.getScore());
        assertEquals(5, snakeGame.getSnakeLength());
    }
}