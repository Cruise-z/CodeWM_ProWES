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
        // Main.main does not affect the state of the game, so we just verify the initial state of a new Game object.
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;

        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Initial state should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to ensure no new tiles are added after the move.
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board");
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move LEFT should match expected state");
        assertEquals(4, game.getScore(), "Score should increase by 4 due to merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn to ensure no new tiles are added after a no-op move.
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board");
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should remain unchanged after no-op move LEFT");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn to ensure no new tiles are added after setting the board.
        game.setBoardFixture(new int[][]{
                {1024, 512, 256, 128},
                {64, 32, 16, 8},
                {4, 2, 1024, 0}, // 1024 tile to trigger win condition
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.isWon(), "Game should be won if a tile reaches 2048 or higher");
    }
}