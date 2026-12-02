
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not leave any state for testing, so we focus on Game initialization
        int[][] board = game.getBoard();
        int zeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    zeroCount++;
                }
            }
        }
        assertEquals(14, zeroCount, "There should be exactly 14 zero cells after initialization");
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where a single move can cause a merge but double mergers are impossible
        // Example: Row [2, 2, 2, 0]. Move Left. Resulting Row [4, 2, 0, 0]. Score += 4
        // Note: Spawn is disabled to ensure no additional random elements affect our test.
        // Using setBoardFixture to set a known board state.
        // Expected: After moving Left, row becomes [4, 2, 0, 0]. Score becomes 4
        // No spawn should occur as post-move spawn is disabled.

        // Given
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // When
        boolean moved = game.move(Main.Direction.LEFT);

        // Then
        assertTrue(moved, "Move LEFT should have resulted in a change to the board.");
        int[][] resultingBoard = game.getBoard();
        assertEquals(4, resultingBoard[0][0], "First element of first row should be 4 after merging.");
        assertEquals(2, resultingBoard[0][1], "Second element of first row should be 2 after merging.");
        assertEquals(0, resultingBoard[0][2], "Third element of first row should be 0 after merging.");
        assertEquals(0, resultingBoard[0][3], "Fourth element of first row should be 0 after merging.");
        assertEquals(4, game.getScore(), "Score should be 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where a move is a no-op, meaning no tiles move and score doesn't change.
        // Example: Row [2, 0, 0, 0]. Move Left. Resulting Row [2, 0, 0, 0]. Score += 0
        // Note: Spawn is enabled but since no move occurs, no spawn should happen.
        // Using setBoardFixture to set a known board state.
        // Expected: After moving Left, row remains [2, 0, 0, 0]. Score remains 0.
        // No spawn should occur as no move was made.

        // Given
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // When
        boolean moved = game.move(Main.Direction.LEFT);

        // Then
        assertFalse(moved, "Move LEFT should have been a no-op, so the board should not have changed.");
        int[][] resultingBoard = game.getBoard();
        assertEquals(2, resultingBoard[0][0], "First element of first row should be 2 after no-op merge.");
        assertEquals(0, resultingBoard[0][1], "Second element of first row should be 0 after no-op merge.");
        assertEquals(0, resultingBoard[0][2], "Third element of first row should be 0 after no-op merge.");
        assertEquals(0, resultingBoard[0][3], "Fourth element of first row should be 0 after no-op merge.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op merge.");
    }

    @Test
    public void testWinDetection() {
        // Setup a board where a single tile has the value 2048, which is the winning condition.
        // Using setBoardFixture to set a known board state.
        // Expected: isWon() should return true.

        // Given
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // When & Then
        assertTrue(game.isWon(), "A tile with value 2048 exists, so the game should be won.");
    }
}