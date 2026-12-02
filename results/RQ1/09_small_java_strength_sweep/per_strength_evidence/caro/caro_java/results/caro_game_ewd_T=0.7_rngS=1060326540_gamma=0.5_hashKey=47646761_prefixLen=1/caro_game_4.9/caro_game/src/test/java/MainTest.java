
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // Fixture: None, Main has no side-effects or input/output operations.
        // Calls: Main.main(String[] args)
        Main.main(new String[0]);
        // Expected: Main.main completes without exceptions
    }

    @Test
    public void testRowWinHorizontally() {
        // Fixture: New game instance with board size of 10x10.
        Main.CaroGame caroGame = new Main.CaroGame(10);

        // Calls: Play nine interleaved moves to form a horizontal win for player X.
        assertAll(
            () -> assertTrue(caroGame.play(0, 0)), // X move at (0, 0)
            () -> assertTrue(caroGame.play(0, 5)), // O move at (0, 5)
            () -> assertTrue(caroGame.play(0, 1)), // X move at (0, 1)
            () -> assertTrue(caroGame.play(0, 6)), // O move at (0, 6)
            () -> assertTrue(caroGame.play(0, 2)), // X move at (0, 2)
            () -> assertTrue(caroGame.play(0, 7)), // O move at (0, 7)
            () -> assertTrue(caroGame.play(0, 3)), // X move at (0, 3)
            () -> assertTrue(caroGame.play(0, 8)), // O move at (0, 8)
            () -> assertTrue(caroGame.play(0, 4))  // X move at (0, 4) - winning move for X
        );

        // Expected results.
        assertAll(
            () -> assertEquals(Character.valueOf('X'), caroGame.getWinner()),  // Winner should be X
            () -> assertFalse(caroGame.isDraw()),                              // It is not a draw
            () -> assertEquals(9, caroGame.getHistorySize()),                  // History should have 9 entries
            () -> assertEquals('X', caroGame.getCell(0, 0)),                 // Cell (0, 0) should have X
            () -> assertEquals('X', caroGame.getCell(0, 1)),                 // Cell (0, 1) should have X
            () -> assertEquals('X', caroGame.getCell(0, 2)),                 // Cell (0, 2) should have X
            () -> assertEquals('X', caroGame.getCell(0, 3)),                 // Cell (0, 3) should have X
            () -> assertEquals('X', caroGame.getCell(0, 4))                  // Cell (0, 4) should have X
        );
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture: New game instance with board size of 3x3.
        Main.CaroGame caroGame = new Main.CaroGame(3);

        // Calls: Play two moves, second is to an already occupied cell.
        assertAll(
            () -> assertTrue(caroGame.play(0, 0)), // X move at (0, 0)
            () -> assertFalse(caroGame.play(0, 0)) // Invalid move at (0, 0) - already occupied
        );

        // Expected results.
        assertAll(
            () -> assertEquals('O', caroGame.getCurrentPlayer()),  // Current player should be O (did not switch because of the invalid move)
            () -> assertEquals(1, caroGame.getHistorySize()),          // History should have 1 entry
            () -> assertEquals('X', caroGame.getCell(0, 0)),          // Cell (0, 0) should have X (remains unchanged)
            () -> assertNull(caroGame.getWinner())                    // Winner should still be null
        );
    }
}