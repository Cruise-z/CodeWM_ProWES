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
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a specific board state and disable spawn.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left and check the resulting board and score.
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match the expected state after moving left.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two tiles.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a specific board state and enable spawn.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Perform a no-op move and check the resulting board and score.
        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board.");
        assertArrayEquals(fixture, game.getBoard(), "Board should remain unchanged after a no-op move.");
        assertEquals(0, game.getScore(), "Score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile and disable spawn.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if the game is won.
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present.");
    }
}