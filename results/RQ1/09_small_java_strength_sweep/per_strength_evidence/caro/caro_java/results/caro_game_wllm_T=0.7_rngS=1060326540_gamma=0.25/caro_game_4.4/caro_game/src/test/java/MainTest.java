
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainEntrypoint() {
        // Call the main method and expect no exceptions
        Main.main(new String[0]);
    }

    @Test
    void testRowWinHorizontally() {
        // Setup: Create a 10x10 caro game board
        Main.CaroGame game = new Main.CaroGame(10);

        // Actions:
        // 'X' plays at (0,0)
        assertTrue(game.play(0, 0));
        // 'O' plays at (1,0)
        assertTrue(game.play(1, 0));
        // 'X' plays at (0,1)
        assertTrue(game.play(0, 1));
        // 'O' plays at (1,1)
        assertTrue(game.play(1, 1));
        // 'X' plays at (0,2)
        assertTrue(game.play(0, 2));
        // 'O' plays at (1,2)
        assertTrue(game.play(1, 2));
        // 'X' plays at (0,3)
        assertTrue(game.play(0, 3));
        // 'O' plays at (1,3)
        assertTrue(game.play(1, 3));
        // 'X' wins with 5 in a row at (0,0..0,4)
        assertTrue(game.play(0, 4));

        // Verify:
        // Check the winning conditions
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        // Check the history size to ensure 9 moves have been recorded
        assertEquals(9, game.getHistorySize());
        // Check the board for correct placement of 'X' stones
        for (int col = 0; col < 5; col++) {
            assertEquals('X', game.getCell(0, col));
        }
    }

    @Test
    void testInvalidMoveInvariance() {
        // Setup: Create a 3x3 caro game board
        Main.CaroGame game = new Main.CaroGame(3);

        // Actions:
        // 'X' plays at (0,0) should succeed
        assertTrue(game.play(0, 0));
        // 'O' tries to play at the already occupied (0,0) should fail without affecting any state
        assertFalse(game.play(0, 0));

        // Verify:
        // Check that the player toggle correctly after first successful play, stays the same after failing second play
        assertEquals('O', game.getCurrentPlayer());
        // History increment should only reflect one successful play
        assertEquals(1, game.getHistorySize());
        // Check that the board reflects only one move
        assertEquals('X', game.getCell(0, 0));
        // No winner yet as the board isn't fully filled and only one move
        assertNull(game.getWinner());
    }
}