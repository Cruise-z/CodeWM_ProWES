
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
        // Main.main does not affect game state directly, so we just construct a new Game
        Main.main(new String[0]);
        assertNotNull(game.getBoard());
        assertEquals(0, game.getScore());
        // Ensure there are exactly two non-zero tiles on the board
        int nonZeroTilesCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set fixture to [2, 2, 2, 0] in the first row, disable post-move spawn
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left, expect [4, 2, 0, 0] in the first row and score of 4
        assertTrue(game.move(Main.Direction.LEFT));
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
        // Set fixture to [2, 0, 0, 0] in the first row, enable post-move spawn
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move left, expect no change in the board and score of 0
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(fixture, game.getBoard());
        assertEquals(0, game.getScore());

        // Ensure no tile was spawned
        int nonZeroTilesCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(1, nonZeroTilesCount);
    }

    @Test
    public void testWinDetection() {
        // Set fixture to contain a 2048 tile, disable post-move spawn
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if game is won
        assertTrue(game.isWon());
    }
}