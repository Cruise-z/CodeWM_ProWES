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
        // After creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // With fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board after move LEFT should be [4,2,0,0]");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // With fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0)
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move LEFT should be a no-op.");
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged after no-op move.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // With a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);
        assertTrue(game.isWon(), "isWon() should return true with a 2048 tile present.");
    }
}