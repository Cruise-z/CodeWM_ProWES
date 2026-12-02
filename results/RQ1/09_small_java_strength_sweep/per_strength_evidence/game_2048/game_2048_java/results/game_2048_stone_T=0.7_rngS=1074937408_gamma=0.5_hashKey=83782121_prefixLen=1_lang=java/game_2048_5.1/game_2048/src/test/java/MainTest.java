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
        // Main.entrypoint is a thin, headless entry that constructs a Game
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
        // Disable spawn to prevent interference with the score
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawnEnabled for predictable results

        assertTrue(game.move(Main.Direction.LEFT), "Moving LEFT was a no-op when expected to merge tiles");

        int[][] expectedStateAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] actualState = game.getBoard();
        assertArrayEquals(expectedStateAfterMove, actualState, "Board state did not match the expected state");
        assertEquals(4, game.getScore(), "Expected score increase by 4 due to merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true); // Enable spawnEnabled for predictable results

        assertFalse(game.move(Main.Direction.LEFT), "Moving LEFT was expected to be a no-op but resulted in board change");

        int[][] expectedState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] actualState = game.getBoard();
        assertArrayEquals(expectedState, actualState, "Board state unexpectedly changed");
        assertEquals(0, game.getScore(), "Expected no change in score");
    }

    @Test
    public void testWinDetection() {
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawnEnabled for predictable results

        assertTrue(game.isWon(), "Game should detect win condition for any 2048 tile");
    }
}