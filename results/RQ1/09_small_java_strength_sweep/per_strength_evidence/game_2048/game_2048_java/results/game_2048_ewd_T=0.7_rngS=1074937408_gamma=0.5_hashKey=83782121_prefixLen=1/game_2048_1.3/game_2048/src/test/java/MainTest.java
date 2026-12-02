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
        // Main.main does not affect the state of the game, so we just ensure the game is initialized correctly.
        assertTrue(game.getScore() == 0);
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to avoid additional tiles being spawned during the test
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn to ensure no tile is spawned on no-op move
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Disable spawn to avoid additional tiles being spawned during the test
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        assertTrue(game.isWon());
    }
}