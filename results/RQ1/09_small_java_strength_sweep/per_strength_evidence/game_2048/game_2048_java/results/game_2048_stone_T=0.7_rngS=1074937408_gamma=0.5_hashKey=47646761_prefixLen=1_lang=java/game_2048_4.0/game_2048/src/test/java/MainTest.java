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
        // Test if board has exactly two non-zero tiles after creation
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after creation.");

        // Test if score is 0 after creation
        assertEquals(0, game.getScore(), "Score should be 0 after creation.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Create a board fixture with row [2, 2, 2, 0]
        int[][] testBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, false);

        // Move LEFT and test board and score
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [4, 2, 0, 0] after move LEFT with fixture [2, 2, 2, 0].");

        assertEquals(4, game.getScore(), "Score should increase by 4 after move LEFT with fixture [2, 2, 2, 0].");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Create a board fixture with row [2, 0, 0, 0]
        int[][] testBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, true);

        // Move LEFT and test board and score
        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should be [2, 0, 0, 0] after no-op move LEFT with fixture [2, 0, 0, 0].");

        assertEquals(false, boardChanged, "Board should not have changed after no-op move LEFT with fixture [2, 0, 0, 0].");

        assertEquals(0, game.getScore(), "Score should be 0 after no-op move LEFT with fixture [2, 0, 0, 0].");

        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(1, nonZeroTileCount, "Board should have exactly one non-zero tile after no-op move LEFT with fixture [2, 0, 0, 0]. No tile should have spawned.");
    }

    @Test
    public void testWinDetection() {
        // Create a board fixture with one 2048 tile
        int[][] testBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testBoard, false);

        // Test if isWon() returns true with board containing 2048
        assertTrue(game.isWon(), "isWon() should return true after setting board to [2048, 0, 0, 0].");

        // Test if isWon() returns false with board not containing 2048
        game.reset();
        assertFalse(game.isWon(), "isWon() should return false after resetting the board.");
    }
}