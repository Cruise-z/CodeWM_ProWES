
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
        // Verify that the game has exactly two non-zero tiles and score is 0 after construction
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles initially.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a row [2, 2, 2, 0] and spawn disabled
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left, which should result in [4, 2, 0, 0] with a score increase of 4
        game.move(Main.Direction.LEFT);
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should match expected state after move LEFT.");
        assertEquals(4, game.getScore(), "Score should be 4 after merging two 2s.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a row [2, 0, 0, 0] and spawn enabled
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left, which should be a no-op, i.e., board and score remain unchanged
        game.move(Main.Direction.LEFT);
        int[][] expectedBoardAfterMove = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should remain unchanged after a no-op move LEFT.");
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and spawn disabled
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Verify that isWon returns true
        assertTrue(game.isWon(), "isWon should return true when a 2048 tile is present.");
    }
}