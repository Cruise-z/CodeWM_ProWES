import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test simply checks that the entry point runs without errors
        Main.main(new String[]{});
        // No assertion needed as long as no exceptions are thrown
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        game.setFoodPosition(3, 2);
        game.move();
        
        Main.Point headPosition = game.getHeadPosition();
        assertEquals(3, headPosition.x);
        assertEquals(2, headPosition.y);
        
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }

    @Test
    public void testWallCollisionEndsPlay() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Move the snake towards the right edge
        game.move();
        game.move();
        game.move();
        game.move();
        game.move();
        
        assertTrue(game.isGameOver());
    }

    @Test
    public void testSelfCollisionEndsPlay() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        
        // Move the snake down and then right, creating a loop
        game.changeDirection(Main.Direction.DOWN);
        game.move();
        game.changeDirection(Main.Direction.LEFT);
        game.move();
        game.move();
        
        assertTrue(game.isGameOver());
    }
}