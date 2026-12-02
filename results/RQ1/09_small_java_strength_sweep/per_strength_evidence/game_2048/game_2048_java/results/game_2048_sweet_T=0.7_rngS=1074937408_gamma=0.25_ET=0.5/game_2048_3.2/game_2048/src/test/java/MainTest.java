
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
        // Main.main does not affect any static state that can be asserted here, so we focus on Game
        assertNotNull(game.getBoard());
        assertEquals(2, countNonZeroTiles(game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a known board state with spawn disabled
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify board state after move
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a known board state with spawn enabled
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left (no change)
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board state is unchanged
        assertArrayEquals(boardFixture, game.getBoard());

        // Verify score is unchanged
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Set a known board state with a 2048 tile and spawn disabled
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check win condition
        assertTrue(game.isWon());
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            assertArrayEquals(expected[r], actual[r]);
        }
    }
}