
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
        // Set a fixture with a row [2, 2, 2, 0] and disable spawning
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify the expected board state and score
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a row [2, 0, 0, 0] and enable spawning
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify that the board and score remain unchanged
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and disable spawning
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixtureBoard, false);

        // Verify that isWon returns true
        assertTrue(game.isWon());
    }
}