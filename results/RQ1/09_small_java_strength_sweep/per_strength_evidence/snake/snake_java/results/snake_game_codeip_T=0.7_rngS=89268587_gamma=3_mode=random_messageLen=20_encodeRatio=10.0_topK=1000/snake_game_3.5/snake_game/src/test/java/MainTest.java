// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        // Initialize a 5x5 game grid for each test
        game = new Main.SnakeGame(5, 5);
    }

    // A01 | Main | public static void main(String[] args)
    @Test
    public void testMainEntrypoint() {
        // This test checks that Main.main returns normally without throwing
        // Since the main method is deterministic and does no external IO, we test it by invoking it
        Main.main(new String[]{});
        // This test does not have a direct way to verify internal state,
        // but we ensure no exceptions are thrown and no external IO occurs.
    }

    // A07 | Main.SnakeGame | public void changeDirection(Main.Direction direction)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    @Test
    public void testDirectionReversalIgnored() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, snake length=2, body at [(2, 2), (1, 2)]
        
        // Requesting LEFT (immediate reversal is ignored)
        game.changeDirection(Main.Direction.LEFT); 
        
        // Move snake, which will go to (3, 2) because LEFT request was ignored and it was originally going RIGHT
        game.move();
        
        // Verify head position is (3, 2), score is 0, game is not over, length is 2
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    // A09 | Main.SnakeGame | public void setFoodPosition(int x, int y)
    // A08 | Main.SnakeGame | public void move()
    // A04 | Main.SnakeGame | public Main.Point getHeadPosition()
    // A05 | Main.SnakeGame | public int getScore()
    // A14 | Main.SnakeGame | public int getSnakeLength()
    // A06 | Main.SnakeGame | public boolean isGameOver()
    @Test
    public void testFoodConsumptionAndGrowth() {
        // Initial state: direction=RIGHT, score=0, gameOver=false, snake length=2, body at [(2, 2), (1, 2)]
        
        // Place food at (3, 2), which is the next move position if the snake goes RIGHT
        game.setFoodPosition(3, 2);
        
        // Move snake, which will go to (3, 2), consume food, increase score, grow length by 1
        game.move();
        
        // Verify head position is (3, 2), score is 1, game is not over, length is 3
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertEquals(3, game.getSnakeLength());
        assertFalse(game.isGameOver());
    }
}