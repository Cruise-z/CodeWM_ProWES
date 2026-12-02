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
        // Test if board has exactly two non-zero tiles after creating a Game
        int nonZeroTileCount = 0;
        int[][] board = game.getBoard();
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after creation.");

        // Test if initial score is 0
        assertEquals(0, game.getScore(), "Score should be 0 after creation.");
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

        boolean changed = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;

        int[][] actualBoard = game.getBoard();
        assertEquals(expectedScore, game.getScore(), "Score after move LEFT with fixture should be 4.");
        assertArrayEquals(expectedBoard, actualBoard, "Board after move LEFT with fixture should be [[4, 2, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0]]");

        assertEquals(true, changed, "Board should have changed.");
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

        boolean changed = game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;

        int[][] actualBoard = game.getBoard();
        assertEquals(expectedScore, game.getScore(), "Score after no-op LEFT with fixture should be 0.");
        assertArrayEquals(expectedBoard, actualBoard, "Board after no-op LEFT with fixture should be unchanged: [[2, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0], [0, 0, 0, 0]]");

        assertEquals(false, changed, "Board should NOT have changed.");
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

        assertEquals(true, gameWon, "isWon() should return true for a board containing 2048.");
    }
}