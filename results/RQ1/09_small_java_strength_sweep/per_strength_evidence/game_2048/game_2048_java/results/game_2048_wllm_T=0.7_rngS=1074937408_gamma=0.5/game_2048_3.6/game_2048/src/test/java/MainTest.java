
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01, A02, A04, A05
        Main.Game game = new Main.Game();
        int[][] board = game.getBoard();
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // Check that there are exactly two non-zero tiles on the board
        long nonZeroTileCount = Arrays.stream(board)
                                      .flatMapToInt(Arrays::stream)
                                      .filter(cell -> cell != 0)
                                      .count();
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board");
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

        assertTrue(game.move(Main.Direction.LEFT));
        assertEquals(4, game.getScore(), "Score after merge should be 4");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should match expected state");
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

        assertFalse(game.move(Main.Direction.LEFT));
        assertEquals(0, game.getScore(), "Score should remain 0");

        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()), "Board should remain unchanged");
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
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "isWon() should return true when there's a 2048 tile");
    }
}