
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
        int nonZeroTileCount = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board after initialization");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02, A10, A08, A04, A05
        // Setup a board where a single move results in a merge without double merging
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change to the board");
        int[][] boardAfterMove = game.getBoard();
        assertEquals(4, boardAfterMove[0][0], "First tile after LEFT merge should be 4");
        assertEquals(2, boardAfterMove[0][1], "Second tile after LEFT merge should be 2");
        assertEquals(0, boardAfterMove[0][2], "Third tile after LEFT merge should be 0");
        assertEquals(0, boardAfterMove[0][3], "Fourth tile after LEFT merge should be 0");
        assertEquals(4, game.getScore(), "Score after LEFT merge should be 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02, A10, A08, A04, A05
        // Setup a board where a move is a no-op
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");
        int[][] boardAfterNoOpMove = game.getBoard();
        assertEquals(2, boardAfterNoOpMove[0][0], "First tile after no-op LEFT move should be 2");
        assertEquals(0, boardAfterNoOpMove[0][1], "Second tile after no-op LEFT move should be 0");
        assertEquals(0, boardAfterNoOpMove[0][2], "Third tile after no-op LEFT move should be 0");
        assertEquals(0, boardAfterNoOpMove[0][3], "Fourth tile after no-op LEFT move should be 0");
        assertEquals(0, game.getScore(), "Score after no-op LEFT move should remain 0");
    }

    @Test
    public void testWinDetection() {
        // A02, A10, A06
        // Setup a board where a win condition is met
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