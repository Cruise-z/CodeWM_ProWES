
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
        int nonZeroTilesCount = 0;

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a specific board state
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn after move

        // Move left, which should result in a merge and score update
        boolean moveResult = game.move(Main.Direction.LEFT);

        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(moveResult);
        assertArrayEquals(expectedBoardAfterMove, game.getBoard());
        assertEquals(4, game.getScore()); // Score should increase by the value of the merged tile
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a specific board state
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, true); // Enable spawn after move

        // Move left, which should result in a no-op
        boolean moveResult = game.move(Main.Direction.LEFT);

        int[][] expectedBoardAfterMove = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertFalse(moveResult);
        assertArrayEquals(expectedBoardAfterMove, game.getBoard());
        assertEquals(0, game.getScore()); // Score should remain unchanged
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false); // Disable spawn after move

        assertTrue(game.isWon());
    }
}