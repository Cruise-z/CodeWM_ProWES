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
        // Main.main(String[] args) is a thin, headless entrypoint that constructs a deterministic Game and returns immediately.
        // We cannot directly test Main.main, but we can verify the state of a newly created Game object.
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Board should have exactly two non-zero tiles and score should be 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount);
        assertEquals(0, score);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a row [2, 2, 2, 0] and disable spawn
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Expected row after move LEFT is [4, 2, 0, 0] and score should increase by 4
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertTrue(moved);
        assertArrayEquals(expectedBoard, boardAfterMove);
        assertEquals(4, scoreAfterMove);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a row [2, 0, 0, 0] and enable spawn
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move LEFT
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Expected row after move LEFT is [2, 0, 0, 0] and score should remain 0
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertFalse(moved);
        assertArrayEquals(expectedBoard, boardAfterMove);
        assertEquals(0, scoreAfterMove);
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a board containing a 2048 tile and disable spawn
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check if the game is won
        boolean isWon = game.isWon();

        assertTrue(isWon);
    }
}