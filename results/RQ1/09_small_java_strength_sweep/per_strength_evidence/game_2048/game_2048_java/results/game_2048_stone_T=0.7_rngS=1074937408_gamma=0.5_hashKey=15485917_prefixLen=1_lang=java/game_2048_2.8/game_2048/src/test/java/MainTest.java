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
        // Check that the initial board has exactly two non-zero tiles
        int nonZeroTiles = 0;
        int[][] board = game.getBoard();
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "Initial board should have exactly two non-zero tiles");

        // Check that the initial score is 0
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left and check the result
        assertTrue(game.move(Main.Direction.LEFT), "Board should have changed");

        // Expected board after move left
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Verify the board state
        int[][] board = game.getBoard();
        assertArrayEquals(expectedBoard, board, "Board state after move left should match expected state");

        // Verify the score
        assertEquals(4, game.getScore(), "Score should be 4 after merging 2+2");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move left which is a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Board should not have changed");

        // Expected board after move left
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Verify the board state
        int[][] board = game.getBoard();
        assertArrayEquals(expectedBoard, board, "Board state after no-op move left should match expected state");

        // Verify the score
        assertEquals(0, game.getScore(), "Score should be 0 after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        }, false);

        // Check win condition
        assertTrue(game.isWon(), "Should detect a win with a 2048 tile on the board");

        // Move left which is a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Board should not have changed");

        // Check win condition again after no-op
        assertTrue(game.isWon(), "Should still detect a win with a 2048 tile on the board after no-op move");
    }
}