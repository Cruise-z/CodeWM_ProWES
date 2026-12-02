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
        // Check that the initial board has exactly two non-zero tiles
        int nonZeroTiles = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles, "Initial board should have exactly two non-zero tiles");

        // Check that the initial score is 0
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawning for this test
        game.setBoardFixture(new int[][] {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left should merge the first row to [4, 2, 0, 0]
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify board after move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score increased by 4 due to the merge of two 2's
        assertEquals(4, game.getScore());

        // Another left move should be a no-op
        assertFalse(game.move(Main.Direction.LEFT));
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Disable spawning for this test
        game.setBoardFixture(new int[][] {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left should be a no-op
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board remains unchanged
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score remains unchanged
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Disable spawning for this test
        game.setBoardFixture(new int[][] {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        }, false);

        // Check win detection with a 2048 tile
        assertTrue(game.isWon());
    }
}