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
        // Main.entrypoint is a thin, headless entry that initializes game state
        Main.main(new String[]{});

        Main.Game testGame = new Main.Game();

        // Board has at most two non-zero tiles
        int nonZeroTileCount = 0;
        int[][] board = testGame.getBoard();
        for (int i = 0; i < board.length; ++i) {
            for (int j = 0; j < board[i].length; ++j) {
                if (board[i][j] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertTrue(nonZeroTileCount <= 2, "Board has more than two non-zero tiles");

        assertEquals(0, testGame.getScore(), "Initial score should be 0 after constructing a Game");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to prevent interference with the deterministic test
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT), "Expected move to be valid");
        int[][] expectedState = new int[][]{
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] currentState = game.getBoard();
        assertArrayEquals(expectedState, currentState, "Expected a single tile to merge into 4 and the next tile to stay as 2");

        assertEquals(4, game.getScore(), "Expected a score increase by 4 due to one merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Disable spawn to prevent interference with the deterministic test
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT), "Expected move to be a no-op");
        int[][] expectedState = new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        int[][] currentState = game.getBoard();
        assertArrayEquals(expectedState, currentState, "Expected no change after no-op move");

        assertEquals(0, game.getScore(), "Expected no change in score after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Disable spawn to prevent interference with the deterministic test
        game.setBoardFixture(new int[][]{
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        }, false);

        assertTrue(game.isWon(), "Expected game state to indicate win due to tile with 2048");
    }
}