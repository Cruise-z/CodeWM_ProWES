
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
        // Main.main does not change game state directly; just ensure new Game is constructed properly
        Main.main(new String[0]);

        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;

        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles after Game construction.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to ensure consistent testing
        game.setBoardFixture(new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Move LEFT
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should have modified the board.");

        // Verify board state after merge
        int[][] expectedBoard = {{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        int[][] currentBoard = game.getBoard();

        assertArrayEquals(expectedBoard, currentBoard, "Board should match expected state after merge.");
        assertEquals(4, game.getScore(), "Score should have increased by 4 after merging tiles of value 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn but start with a board that allows no move
        game.setBoardFixture(new int[][]{{2, 0, 0, 0}, {0, 4, 0, 0}, {0, 0, 8, 0}, {0, 0, 0, 16}}, true);

        // Attempt move LEFT
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should have been a no-op, so board state did not change.");

        // Verify board state and score remain unchanged
        int[][] currentBoard = game.getBoard();
        int[][] expectedBoard = {{2, 0, 0, 0}, {0, 4, 0, 0}, {0, 0, 8, 0}, {0, 0, 0, 16}};

        assertArrayEquals(expectedBoard, currentBoard, "Board should remain unchanged after no-op move.");
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup a board with a 2048 tile
        game.setBoardFixture(new int[][]{{1024, 1024, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        assertTrue(game.isWon(), "A 2048 tile should result in a won game.");

        // Verify no loss detection
        assertFalse(game.isLost(), "A 2048 tile should result in a won game, not a lost game.");
    }
}