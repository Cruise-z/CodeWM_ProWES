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

        // Board has exactly two non-zero tiles and score is 0.
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int value : row) {
                if (value != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, score);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture row with [2, 2, 2, 0] and disable spawn.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT.
        boolean moved = game.move(Main.Direction.LEFT);

        // Expected result: row [4, 2, 0, 0] and score increases by 4.
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertTrue(moved);
        assertArrayEquals(expectedBoard, actualBoard);
        assertEquals(4, actualScore);
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture row with [2, 0, 0, 0] and enable spawn.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT.
        boolean moved = game.move(Main.Direction.LEFT);

        // Expected result: board unchanged and score unchanged (0).
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertFalse(moved);
        assertArrayEquals(expectedBoard, actualBoard);
        assertEquals(0, actualScore);
    }

    @Test
    public void testWinDetection() {
        // Set a fixture board with a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won.
        boolean won = game.isWon();

        assertTrue(won);
    }
}