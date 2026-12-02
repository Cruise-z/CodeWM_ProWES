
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
        // A01, A02, A04, A05
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // Verify that there are exactly two non-zero tiles on the board
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true when the board changes");

        int[][] expectedBoardAfterMerge = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoardAfterMerge, game.getBoard(), "Board should match expected state after merging");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false when it's a no-op");

        // Verify the board remains unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged for no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged for no-op move");

        // Verify no spawn occurs
        fixtureBoard[0][1] = 2; // Expected spawn at (0,1)
        assertFalse(checkIfBoardsMatch(fixtureBoard, game.getBoard()), "No new tile should be spawned after a no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "isWon() should return true when there's a 2048 tile on the board");
    }

    private boolean checkIfBoardsMatch(int[][] board1, int[][] board2) {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board1[r][c] != board2[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }
}