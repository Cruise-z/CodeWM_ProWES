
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
        // Verify that the game has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTiles = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "The score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a merge is possible and spawn is disabled
        int[][] fixtureBoard = new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left, which should result in a single merge and score update
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change to the board.");

        // Verify the expected board state and score
        board = game.getBoard();
        assertArrayEquals(new int[]{4, 2, 0, 0}, board[0], "Row 0 should be [4, 2, 0, 0] after merging.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Row 1 should remain [0, 0, 0, 0] after merging.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Row 2 should remain [0, 0, 0, 0] after merging.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Row 3 should remain [0, 0, 0, 0] after merging.");
        assertEquals(4, game.getScore(), "The score should be 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where no move is possible
        int[][] fixtureBoard = new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left, which should result in a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op.");

        // Verify the expected board state and score
        board = game.getBoard();
        assertArrayEquals(new int[]{2, 0, 0, 0}, board[0], "Row 0 should remain [2, 0, 0, 0] after no-op move.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[1], "Row 1 should remain [0, 0, 0, 0] after no-op move.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[2], "Row 2 should remain [0, 0, 0, 0] after no-op move.");
        assertArrayEquals(new int[]{0, 0, 0, 0}, board[3], "Row 3 should remain [0, 0, 0, 0] after no-op move.");
        assertEquals(0, game.getScore(), "The score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture where a win condition is met
        int[][] fixtureBoard = new int[][] {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify that the game reports a win
        assertTrue(game.isWon(), "The game should report a win with a 2048 tile.");
    }
}