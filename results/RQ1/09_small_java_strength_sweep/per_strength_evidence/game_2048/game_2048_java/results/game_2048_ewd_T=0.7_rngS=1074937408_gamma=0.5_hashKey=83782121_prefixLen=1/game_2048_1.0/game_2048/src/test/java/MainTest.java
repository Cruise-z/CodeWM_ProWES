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
        // Main.main(String[] args) is headless and does not leave persistent state.
        Main.main(new String[]{});

        // Check initial state invariants: two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        int score = game.getScore();

        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }

        assertEquals(2, nonZeroCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture row [2, 2, 2, 0] with spawn disabled.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT.
        assertTrue(game.move(Main.Direction.LEFT), "Move should change the board.");

        // Expected board after move LEFT: [4, 2, 0, 0].
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "Board state should match expected after move LEFT.");
        assertEquals(4, score, "Score should increase by 4 after move LEFT.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture row [2, 0, 0, 0] with spawn enabled.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT.
        assertFalse(game.move(Main.Direction.LEFT), "Move should not change the board.");

        // Expected board after move LEFT: [2, 0, 0, 0].
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertArrayEquals(expectedBoard, actualBoard, "Board state should remain unchanged after no-op move LEFT.");
        assertEquals(0, score, "Score should remain 0 after no-op move LEFT.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and spawn disabled.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check win condition.
        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board.");
    }
}