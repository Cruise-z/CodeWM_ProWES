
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

        int nonZeroCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                nonZeroCount += (cell != 0) ? 1 : 0;
            }
        }

        assertEquals(2, nonZeroCount, "After creating a Game, there should be exactly two non-zero tiles.");
        assertEquals(0, initialScore, "After creating a Game, the score should be 0.");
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;

        int[][] resultingBoard = game.getBoard();
        int resultingScore = game.getScore();

        assertTrue(boardChanged, "The board should have changed after the move.");
        assertArrayEquals(expectedBoard, resultingBoard, "The board should have a single merge and no subsequent merges in the same move.");
        assertEquals(expectedScore, resultingScore, "The score should increase by 4 after the merge.");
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

        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        int[][] resultingBoard = game.getBoard();
        int resultingScore = game.getScore();

        assertFalse(boardChanged, "The board should not have changed for a no-op move.");
        assertArrayEquals(expectedBoard, resultingBoard, "The board should remain unchanged for a no-op move.");
        assertEquals(expectedScore, resultingScore, "The score should not have increased for a no-op move.");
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

        boolean gameWon = game.isWon();

        assertTrue(gameWon, "The game should be won if any tile is at least 2048.");
    }
}