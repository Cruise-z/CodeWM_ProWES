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
        // Main.main does not affect game state directly, so we just ensure the game object is correctly initialized.
        assertEquals(0, game.getScore());
        assertTrue(game.getBoard().length == 4);
        for (int[] row : game.getBoard()) {
            assertEquals(4, row.length);
            int nonZeroCount = 0;
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
            assertTrue(nonZeroCount <= 2); // At most two non-zero tiles initially
        }
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable spawn to prevent additional tiles from being added
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Move left, expect [4, 2, 0, 0] in the first row, score should be 4
        assertTrue(game.move(Main.Direction.LEFT));
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore());

        // Move left again, expect no change, score should remain 4
        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(expectedBoard, game.getBoard());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable spawn but use a fixture that will not change after a move
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        // Move left, expect no change, score should remain 0
        assertFalse(game.move(Main.Direction.LEFT));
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
        // Use a fixture with a 2048 tile to test win condition
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        // Check if the game is won
        assertTrue(game.isWon());
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual[i]);
        }
    }
}