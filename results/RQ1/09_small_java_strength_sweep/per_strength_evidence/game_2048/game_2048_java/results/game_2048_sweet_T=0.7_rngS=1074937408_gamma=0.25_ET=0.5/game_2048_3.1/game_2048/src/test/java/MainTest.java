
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
        // Main.main does not affect any static state that can be asserted here, so we focus on Game
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles in the initial state.");
        assertEquals(0, game.getScore(), "The initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a known board state with spawn disabled
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left, which should result in a single merge and updated score
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change.");

        // Verify the board state after the move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after merging.");

        // Verify the score is updated correctly
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a known board state with spawn enabled
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left, which should result in no change and no spawn
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should not result in a change.");

        // Verify the board state after the move
        assertArrayEquals(boardFixture, game.getBoard(), "Board should remain unchanged for a no-op move.");

        // Verify the score remains unchanged
        assertEquals(0, game.getScore(), "Score should remain unchanged for a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a known board state with a 2048 tile and spawn disabled
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check that the game is won
        assertTrue(game.isWon(), "Game should be in a won state with a 2048 tile.");
    }
}