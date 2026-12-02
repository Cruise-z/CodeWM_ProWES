
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    // Test case for checking a horizontal win with player X
    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls
        assertTrue(game.play(0, 0));
        assertTrue(game.play(1, 0));
        assertTrue(game.play(0, 1));
        assertTrue(game.play(1, 1));
        assertTrue(game.play(0, 2));
        assertTrue(game.play(1, 2));
        assertTrue(game.play(0, 3));
        assertTrue(game.play(1, 3));
        assertTrue(game.play(0, 4)); // This should make player X win horizontally

        // Expected
        assertEquals(Character.valueOf('X'), game.getWinner());
        assertFalse(game.isDraw());
        assertEquals(9, game.getHistorySize());
        assertEquals('X', game.getCell(0, 0));
        assertEquals('X', game.getCell(0, 1));
        assertEquals('X', game.getCell(0, 2));
        assertEquals('X', game.getCell(0, 3));
        assertEquals('X', game.getCell(0, 4));
    }

    // Test case for checking invalid move invariance
    @Test
    public void testInvalidMoveInvariance() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls
        assertTrue(game.play(0, 0));
        assertFalse(game.play(0, 0)); // Trying to play the same cell again

        // Expected
        assertEquals('O', game.getCurrentPlayer()); // Player toggle did not occur
        assertEquals(1, game.getHistorySize()); // History should remain 1
        assertEquals('X', game.getCell(0, 0));
        assertNull(game.getWinner());
    }

    // Test case for checking the entrypoint stability
    @Test
    public void testMainEntrypoint() {
        // Fixture
        // No specific setup needed

        // Calls
        Main.main(new String[0]);

        // Expected
        // Since the main method is defined as a no-op, there are no side effects to verify.
        // The test simply asserts that no exceptions are thrown.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}