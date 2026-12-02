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
        // Main.main(String[] args) is headless, no I/O, no persistent static state.
        // We cannot directly test Main.main, but we can ensure the Game object is initialized correctly.
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0");
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a single merge possibility.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move should have changed the board");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after the merge");
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "First row should be [4, 2, 0, 0]");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where no move is possible.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move should be a no-op");
        assertEquals(0, scoreAfterMove, "Score should remain 0");
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "First row should remain [2, 0, 0, 0]");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        boolean won = game.isWon();

        assertTrue(won, "Game should be won with a 2048 tile present");
    }
}