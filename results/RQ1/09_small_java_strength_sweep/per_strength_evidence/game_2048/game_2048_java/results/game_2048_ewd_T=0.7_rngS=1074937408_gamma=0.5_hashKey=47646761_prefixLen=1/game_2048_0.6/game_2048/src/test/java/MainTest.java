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
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test with fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean moveResult = game.move(Main.Direction.LEFT);
        assertTrue(moveResult, "Move should return true as the board changed.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board should be [4,2,0,0] after moving LEFT.");

        assertEquals(4, game.getScore(), "Score should increase by 4 after merging [2,2] into 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test with fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0).
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        boolean moveResult = game.move(Main.Direction.LEFT);
        assertFalse(moveResult, "Move should return false as the board did not change.");

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board should remain unchanged after moving LEFT.");

        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Test with a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "Game should be won when a 2048 tile is present.");
    }
}