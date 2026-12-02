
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
        int zeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell == 0) {
                    zeroCount++;
                }
            }
        }
        assertEquals(14, zeroCount, "Board should have exactly two non-zero tiles after initialization");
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
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()));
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
        assertFalse(game.move(Main.Direction.LEFT));
        assertTrue(Arrays.deepEquals(fixtureBoard, game.getBoard()));
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        int[][] fixtureBoard = {
            {1024, 256, 64, 2048},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon());
    }
}