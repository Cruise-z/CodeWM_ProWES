import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // This test ensures that the main entry point runs without errors
        Main.main(new String[]{});
        // Since main() returns normally without side effects, we just verify that no exceptions are thrown
        assertTrue(true, "Main.main should run without throwing exceptions");
    }

    @Test
    public void testDirectionReversalIgnored() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.changeDirection(Main.Direction.LEFT);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        assertEquals(new Main.Point(3, 2), headPosition, "Head should be at (3,2) after moving RIGHT");
        assertEquals(0, score, "Score should remain 0 as no food was consumed");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(2, snakeLength, "Snake length should remain 2 as no food was consumed");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2);
        game.move();

        Main.Point headPosition = game.getHeadPosition();
        int score = game.getScore();
        boolean gameOver = game.isGameOver();
        int snakeLength = game.getSnakeLength();

        assertEquals(new Main.Point(3, 2), headPosition, "Head should be at (3,2) after moving RIGHT onto food");
        assertEquals(1, score, "Score should be 1 as food was consumed");
        assertFalse(gameOver, "Game should not be over");
        assertEquals(3, snakeLength, "Snake length should be 3 after growing from consuming food");
    }
}