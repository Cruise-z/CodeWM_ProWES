
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        Main.Game testGame = new Main.Game();
        int[][] board = testGame.getBoard();
        long numberOfNonZeroTiles = countNonZeroTiles(board);

        assertEquals(2, numberOfNonZeroTiles, "Board should have exactly two non-zero tiles after initialization");
        assertEquals(0, testGame.getScore(), "Score should be 0 after initialization");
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
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should return true since the board changes");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should match expected after LEFT move with no spawn");
        assertEquals(4, game.getScore(), "Score should increase by 4 after LEFT move merging two tiles of 2 into one of 4");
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
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should return false since the board does not change");

        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "Board should remain unchanged after a no-op LEFT move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after a no-op LEFT move with no spawn");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        int[][] fixtureBoard = {
            {1024, 256, 64, 4},
            {128, 32, 16, 2},
            {8, 4, 2, 0},
            {0, 0, 0, 2048} // Winning condition
        };

        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "isWon() should return true when the board contains a 2048 tile");
    }

    private long countNonZeroTiles(int[][] board) {
        return Arrays.stream(board)
                     .flatMapToInt(Arrays::stream)
                     .filter(i -> i != 0)
                     .count();
    }
}