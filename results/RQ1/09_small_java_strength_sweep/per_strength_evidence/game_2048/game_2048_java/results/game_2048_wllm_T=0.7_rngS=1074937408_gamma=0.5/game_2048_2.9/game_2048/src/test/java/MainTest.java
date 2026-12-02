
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

        assertArrayEquals(expectedBoardAfterMerge, game.getBoard(), "Board should match expected after a single merge to the left");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles of value 2 into one tile of value 4");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false when the board does not change");

        // Since the board is the same after the move and spawn is enabled, it should remain unchanged
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after a no-op move");
        assertEquals(0, game.getScore(), "Score should remain at 0 after a no-op move");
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

        assertTrue(game.isWon(), "isWon() should return true when there is a 2048 tile on the board");
    }
}