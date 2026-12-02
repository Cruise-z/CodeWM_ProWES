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
        // Main.main(String[] args) is headless and does not leave persistent static state.
        Main.main(new String[0]);

        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set fixture row [2,2,2,0] and spawn disabled.
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move LEFT results in row [4,2,0,0] and score increases by 4.
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore());

        // No additional spawn occurs.
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set fixture row [2,0,0,0] and spawn enabled.
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move LEFT is a no-op: board unchanged and score unchanged (0).
        assertFalse(game.move(Main.Direction.LEFT));
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(0, game.getScore());

        // No tile spawns on a no-op.
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a board containing a 2048 tile and spawn disabled.
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // isWon() returns true deterministically.
        assertTrue(game.isWon());
    }
}