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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set fixture row [2,2,2,0] and spawn disabled
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved);

        // Verify board is [4, 2, 0, 0]
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score is 4
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set fixture row [2,0,0,0] and spawn enabled
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved);

        // Verify board is unchanged [2,0,0,0]
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score is unchanged (0)
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set board containing a 2048 tile and spawn disabled
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        // Verify isWon() returns true
        assertTrue(game.isWon());
    }
}