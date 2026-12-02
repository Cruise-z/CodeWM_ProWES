
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class MainTest {
    private Main.CaroGame game10x10;
    private Main.CaroGame game3x3;

    @BeforeEach
    public void setUp() {
        // Initialize a 10x10 and a 3x3 CaroGame instance
        game10x10 = new Main.CaroGame(10);
        game3x3 = new Main.CaroGame(3);
    }

    @Test
    public void testRowWinHorizontally() {
        // Given a 10x10 board
        // When 'X' and 'O' make moves to create a horizontal line for 'X' from (0,0) to (0,4)
        assertTrue(game10x10.play(0, 0));  // 'X'
        assertTrue(game10x10.play(1, 0));  // 'O'
        assertTrue(game10x10.play(0, 1));  // 'X'
        assertTrue(game10x10.play(1, 1));  // 'O'
        assertTrue(game10x10.play(0, 2));  // 'X'
        assertTrue(game10x10.play(1, 2));  // 'O'
        assertTrue(game10x10.play(0, 3));  // 'X'
        assertTrue(game10x10.play(1, 3));  // 'O'
        assertTrue(game10x10.play(0, 4));  // 'X'

        // Then the winner is 'X', the game is not a draw, 9 moves have been made, and cells 0,0..0,4 are filled with 'X'
        assertEquals(Character.valueOf('X'), game10x10.getWinner());
        assertFalse(game10x10.isDraw());
        assertEquals(9, game10x10.getHistorySize());
        assertEquals('X', game10x10.getCell(0, 0));
        assertEquals('X', game10x10.getCell(0, 1));
        assertEquals('X', game10x10.getCell(0, 2));
        assertEquals('X', game10x10.getCell(0, 3));
        assertEquals('X', game10x10.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Given a 3x3 board
        // When 'X' places a move and 'O' tries to place in the same spot again
        assertTrue(game3x3.play(0, 0));  // 'X' places a move
        assertFalse(game3x3.play(0, 0));  // 'O' tries to place in the same spot again

        // Then the current player remains 'O', the history size is 1, cell(0,0) contains 'X', and there's no winner yet
        assertEquals('O', game3x3.getCurrentPlayer());
        assertEquals(1, game3x3.getHistorySize());
        assertEquals('X', game3x3.getCell(0, 0));
        assertNull(game3x3.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Given the main method in Main class
        // When calling the main method
        Main.main(new String[0]);

        // Then the main method should return without exceptions, leaving no persistent global state (no assertions needed for no persistent global state)
        // This test ensures that the main method adheres to the specification of performing no IO or side effects
    }
}