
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
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();

        int nonZeroTileCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, initialScore, "Score should be 0 initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;

        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertTrue(moved, "The board should have changed");
        assertArrayEquals(expectedBoard[0], actualBoard[0], "Row 0 should be [4, 2, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[1], "Row 1 should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[2], "Row 2 should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[3], "Row 3 should be [0, 0, 0, 0]");
        assertEquals(expectedScore, actualScore, "Score should be 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertFalse(moved, "The board should not have changed");
        assertArrayEquals(expectedBoard[0], actualBoard[0], "Row 0 should be [2, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[1], "Row 1 should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[2], "Row 2 should be [0, 0, 0, 0]");
        assertArrayEquals(new int[]{0, 0, 0, 0}, actualBoard[3], "Row 3 should be [0, 0, 0, 0]");
        assertEquals(expectedScore, actualScore, "Score should be 0");
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        boolean won = game.isWon();

        assertTrue(won, "The game should be won with a 2048 tile on the board");
    }
}