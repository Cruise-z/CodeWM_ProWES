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
        int score = game.getScore();

        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup fixture with row [2, 2, 2, 0] and disable spawn.
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and check the result.
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(Arrays.deepEquals(expectedBoard, actualBoard), "Board state after moving left should be [4, 2, 0, 0] in the first row.");
        assertEquals(4, score, "Score should increase by 4 after the move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup fixture with row [2, 0, 0, 0] and enable spawn.
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and check the result.
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(Arrays.deepEquals(expectedBoard, actualBoard), "Board state after a no-op move should remain unchanged.");
        assertEquals(0, score, "Score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup fixture with a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check win condition.
        boolean isWon = game.isWon();

        assertTrue(isWon, "With a 2048 tile on the board, isWon() should return true.");
    }
}