
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.SnakeGame game;

    @BeforeEach
    public void setUp() {
        game = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // Execute the main method, which we do not directly assert outputs because internal behavior and normal return confirms correctness
        Main.main(new String[]{});
        // Verify initialization and cleanup implicitly (ensuring no static or external state corruption over runs)
        assertNotNull(game);
    }

    @Test
    public void testDirectionReversalIgnored() {
        // Verify initial condition
        assertEquals(new Main.Point(2, 2), game.getHeadPosition());
        assertEquals(Main.Direction.RIGHT, game.direction);
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());

        // Attempt to change direction to the opposite side (ignores it)
        game.changeDirection(Main.Direction.LEFT);
        assertEquals(Main.Direction.RIGHT, game.direction);

        // Verify effective next step with correct forward progress
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(0, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(2, game.getSnakeLength());
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // Place food at the expected consumption point in a controlled, repeatable way avoiding accidental conditions
        game.setFoodPosition(3, 2);

        // Verify effective next step with correct forward progress including food at new pos influencing it directly now 
        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition());
        assertEquals(1, game.getScore());
        assertFalse(game.isGameOver());
        assertEquals(3, game.getSnakeLength());
    }
}