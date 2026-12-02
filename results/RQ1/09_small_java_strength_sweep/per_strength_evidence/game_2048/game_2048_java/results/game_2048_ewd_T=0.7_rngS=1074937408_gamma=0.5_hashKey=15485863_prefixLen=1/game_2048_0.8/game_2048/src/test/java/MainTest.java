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

        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "The score should be 0 initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Disable post-move spawn to focus on the merge logic
        game.setBoardFixture(new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "The board should match the expected state after moving left.");
        assertEquals(4, score, "The score should increase by 4 after merging two 2 tiles.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Enable post-move spawn but set a fixture where a move is a no-op
        game.setBoardFixture(new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, true);

        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "The board should remain unchanged after a no-op move.");
        assertEquals(0, score, "The score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and disable post-move spawn
        game.setBoardFixture(new int[][]{
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        }, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "The game should be won when there is a 2048 tile on the board.");
    }
}