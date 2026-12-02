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
        // Test if new Game is constructed correctly with two non-zero tiles and score 0
        int nonZeroTileCount = 0;
        int[][] initialBoard = game.getBoard();
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test single merge and score calculation without double merge
        int[][] initialBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int expectedBoard[][] = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] resultingBoard = game.getBoard();

        assertArrayEquals(expectedBoard, resultingBoard, "Board should be [4, 2, 0, 0] in the first row.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test if move is no-op, then no tile is spawned and score remains unchanged
        int[][] initialBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int expectedBoard[][] = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] resultingBoard = game.getBoard();

        assertArrayEquals(expectedBoard, resultingBoard, "Board should be the same after no-op move.");
        assertEquals(0, game.getScore(), "Score should be unchanged after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Test if isWon method correctly detects a winning state
        int[][] initialBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(initialBoard, false);

        boolean won = game.isWon();
        assertTrue(won, "isWon method should return true for board with 2048.");
    }
}