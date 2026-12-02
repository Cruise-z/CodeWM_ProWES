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
        // Test setup
        int[][] initialBoard = game.getBoard();
        int initialScore = game.getScore();

        // Verify initial board has exactly two non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : initialBoard) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles after initialization.");
        
        // Verify initial score is 0
        assertEquals(0, initialScore, "Score should be 0 after game initialization.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup test fixture
        int[][] testFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testFixture, false);

        // Perform a LEFT move
        boolean changed = game.move(Main.Direction.LEFT);

        // Verify board after move
        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoardAfterMove, game.getBoard(), "Board should be correctly transformed after LEFT move.");

        // Verify score increment
        assertEquals(4, game.getScore(), "Score should be incremented by 4 after LEFT move.");

        // Verify that no tile was spawned due to disable spawnEnabled
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have no extra non-zero tile after LEFT move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup test fixture
        int[][] testFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testFixture, true);

        int initialScore = game.getScore();

        // Perform a LEFT move
        boolean changed = game.move(Main.Direction.LEFT);

        // Verify that no move happened
        assertFalse(changed, "LEFT move is no-op when no tile can move.");

        // Verify board did not change
        assertArrayEquals(testFixture, game.getBoard(), "Board should remain unchanged after no-op LEFT move.");

        // Verify score did not increase
        assertEquals(initialScore, game.getScore(), "Score should stay the same after no-op LEFT move.");

        // Verify that no tile was spawned on a no-op
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(1, nonZeroTileCount, "Board should have no extra non-zero tile after no-op LEFT move.");
    }

    @Test
    public void testWinDetection() {
        // Setup test fixture
        int[][] testFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(testFixture, false);

        // Verify win detection
        assertTrue(game.isWon(), "isWon() should return true when there is a 2048 tile on the board.");
    }
}