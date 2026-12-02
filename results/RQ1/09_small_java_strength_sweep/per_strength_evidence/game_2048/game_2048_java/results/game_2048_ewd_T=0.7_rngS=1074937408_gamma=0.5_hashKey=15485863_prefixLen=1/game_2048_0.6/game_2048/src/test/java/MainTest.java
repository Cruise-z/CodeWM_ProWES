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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        int score = game.getScore();

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "The score should be 0 after initializing the game.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test that with fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, board, "The board should be [4,2,0,0] after moving LEFT.");
        assertEquals(4, score, "The score should be 4 after merging tiles.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test that with fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0).
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);
        boolean moved = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertFalse(moved, "The move should be a no-op.");
        assertArrayEquals(expectedBoard, board, "The board should remain unchanged after a no-op move.");
        assertEquals(0, score, "The score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Test that with a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        boolean won = game.isWon();

        assertTrue(won, "The game should be won when there is a 2048 tile on the board.");
    }
}