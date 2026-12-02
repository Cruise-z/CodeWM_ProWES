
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
        // Main.main does not affect the tests, so we focus on the Game object directly
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that the board has exactly two non-zero tiles and the score is 0
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, score);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a known board state
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and verify the board state and score
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Expected board after merging
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Verify board state and score
        assertArrayEquals(expectedBoard, boardAfterMove);
        assertEquals(4, scoreAfterMove);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a known board state
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Perform a no-op move and verify the board state and score
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify board state and score remain unchanged
        assertArrayEquals(fixtureBoard, boardAfterMove);
        assertEquals(0, scoreAfterMove);
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a known board state containing a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify win detection
        assertTrue(game.isWon());
    }
}