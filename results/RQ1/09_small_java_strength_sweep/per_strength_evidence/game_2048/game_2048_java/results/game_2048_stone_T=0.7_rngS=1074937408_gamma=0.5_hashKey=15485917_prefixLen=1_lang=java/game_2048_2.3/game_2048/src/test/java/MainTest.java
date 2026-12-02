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
        assertTrue(game.move(Main.Direction.LEFT), "Move should succeed and board should change");

        // Check the board after the move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move is incorrect");

        // Check the score after the move
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn for this test
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move left which is a no-op
        assertFalse(game.move(Main.Direction.LEFT), "Move should be a no-op and board should not change");

        // Check the board after the move
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after no-op move is incorrect");

        // Check the score after the move
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn for this test
        game.setBoardFixture(new int[][]{
            {1024, 1024, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left to achieve a 2048 tile
        assertTrue(game.move(Main.Direction.LEFT), "Move should succeed and board should change");

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won after achieving a 2048 tile");
    }
}