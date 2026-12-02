
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // A01: public static void main(String[] args)
        // Expected: Main.main returns normally without throwing, does no external IO, and leaves no persistent global state.
        
        // Call the main method without any arguments
        Main.main(new String[]{});
        
        // Since there's no state that can be verified directly without calling internal methods, we rely on the fact that
        // the method did not throw an exception.
    }
    
    @Test
    void testDirectionReversalIgnored() {
        // A02: public SnakeGame(int width, int height)
        // A07: public void changeDirection(Main.Direction direction)
        // A08: public void move()
        // A04: public Main.Point getHeadPosition()
        // A05: public int getScore()
        // A06: public boolean isGameOver()
        // A14: public int getSnakeLength()
        // Expected: From initial RIGHT direction, requesting LEFT is ignored. After move(), head is at (3,2) on a 5x5 grid, score=0, gameOver=false, length=2.
        
        // Initialize a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Verify initial state
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
        
        // Change direction to LEFT which should be ignored
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);
        
        // Move the snake in the current direction (RIGHT)
        game.move();
        
        // Verify new state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }
    
    @Test
    void testFoodConsumptionAndGrowth() {
        // A02: public SnakeGame(int width, int height)
        // A09: public void setFoodPosition(int x, int y)
        // A08: public void move()
        // A04: public Main.Point getHeadPosition()
        // A05: public int getScore()
        // A06: public boolean isGameOver()
        // A14: public int getSnakeLength()
        // Expected: With food at (3,2) on a 5x5 grid, after one move RIGHT the head lands on food: score=1, length grows to 3, head=(3,2), gameOver=false.
        
        // Initialize a new SnakeGame instance
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Place food at (3,2)
        game.setFoodPosition(3, 2);
        assertEquals(new Main.Point(3, 2), game.food);
        
        // Move the snake in the current direction (RIGHT)
        game.move();
        
        // Verify new state after the move
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}