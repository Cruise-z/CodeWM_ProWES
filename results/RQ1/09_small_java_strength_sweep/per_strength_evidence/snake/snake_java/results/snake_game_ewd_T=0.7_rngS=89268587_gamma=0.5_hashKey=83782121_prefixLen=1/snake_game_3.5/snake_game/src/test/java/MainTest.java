import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Fixture: none required beyond the JVM
        // Calls: Main.main with args = new String[]{}
        Main.main(new String[]{});
        // Expected: no exception thrown; method returns; no external IO or System.exit; no persistent global state is modified
        // Derivation: By contract A01, main creates a demo SnakeGame, performs deterministic moves, and returns normally with no side effects
    }

    @Test
    void testDirectionReversalIgnored() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition(), "Initial head position should be (2, 2)");
        assertEquals(2, game.getSnakeLength(), "Initial snake length should be 2");

        // Calls: changeDirection(Main.Direction.LEFT); move(); getHeadPosition(); getScore(); isGameOver(); getSnakeLength()
        game.changeDirection(Main.Direction.LEFT); // Should be ignored
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after invalid direction change");

        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move, head should be at (3, 2)");
        assertEquals(0, game.getScore(), "Score should remain 0 after valid move with no food consumption");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after valid move with no food consumption");

        // Additional call to ensure no further effect from ignored reversal
        game.changeDirection(Main.Direction.LEFT); // Still ignored
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after invalid direction change");

        game.move();
        assertEquals(new Main.Point(4, 2), game.getHeadPosition(), "After move, head should be at (4, 2)");
        assertEquals(0, game.getScore(), "Score should remain 0 after valid move with no food consumption");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after valid move with no food consumption");
    }

    @Test
    void testFoodConsumptionAndGrowth() {
        // Fixture: new Main.SnakeGame(5, 5)
        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(new Main.Point(2, 2), game.getHeadPosition(), "Initial head position should be (2, 2)");
        assertEquals(2, game.getSnakeLength(), "Initial snake length should be 2");

        // Calls: setFoodPosition(3, 2); move(); getHeadPosition(); getScore(); getSnakeLength(); isGameOver()
        game.setFoodPosition(3, 2);
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after setting food position");
        assertEquals(2, game.getHeadPosition(), game.getHeadPosition()); // Ensuring head position hasn't changed prematurely
        assertEquals(0, game.getScore(), "Score should remain 0 after setting food position");
        assertFalse(game.isGameOver(), "Game should not be over");

        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move, head should be at (3, 2)");
        assertEquals(1, game.getScore(), "Score should increase to 1 after landing on food");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should increase to 3 after landing on food");

        // Additional call to ensure no change after landing on food
        game.move();
        assertEquals(new Main.Point(4, 2), game.getHeadPosition(), "After move, head should be at (4, 2)");
        assertEquals(1, game.getScore(), "Score should remain 1 after valid move with no food consumption");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should remain 3 after valid move with no food consumption");

        // Resetting game state to ensure food placement and consumption works again
        game.reset();
        assertEquals(2, game.getSnakeLength(), "Initial snake length after reset should be 2");

        game.setFoodPosition(3, 2);
        assertEquals(2, game.getSnakeLength(), "Snake length should remain 2 after setting food position");
        assertEquals(2, game.getHeadPosition(), game.getHeadPosition()); // Ensuring head position hasn't changed prematurely
        assertEquals(0, game.getScore(), "Score should remain 0 after setting food position");
        assertFalse(game.isGameOver(), "Game should not be over");

        game.move();
        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move, head should be at (3, 2)");
        assertEquals(1, game.getScore(), "Score should increase to 1 after landing on food");
        assertFalse(game.isGameOver(), "Game should not be over");
        assertEquals(3, game.getSnakeLength(), "Snake length should increase to 3 after landing on food");
    }

}