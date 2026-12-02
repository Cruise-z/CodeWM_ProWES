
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
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int num : row) {
                if (num != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board after initialization");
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
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic results

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true when board changes");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should be [4, 2, 0, 0] after LEFT move");

        assertEquals(4, game.getScore(), "Score should be 4 after merging two tiles of value 2 into one tile of value 4");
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
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for testing

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false when board does not change");

        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "Board should remain unchanged after a no-op LEFT move");

        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op LEFT move");

        // Since there were no board changes, no spawn should occur, hence checking the board for any spawned tiles
        for (int[] row : game.getBoard()) {
            for (int num : row) {
                if (num == 2 || num == 4) {
                    fail("Tiles of value 2 or 4 were found on the board after a no-op LEFT move indicating an unwanted spawn");
                }
            }
        }
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        int[][] fixtureBoard = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic results

        assertTrue(game.isWon(), "isWon() should return true when there is a 2048 tile on the board");
    }
}