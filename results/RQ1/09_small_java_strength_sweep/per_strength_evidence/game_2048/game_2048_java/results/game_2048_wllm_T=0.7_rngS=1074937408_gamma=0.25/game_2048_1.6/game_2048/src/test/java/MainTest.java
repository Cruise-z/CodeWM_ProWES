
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
        // Main.main does not affect the tests, so we focus on the Game object directly
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that the board has exactly two non-zero tiles and the score is 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, score, "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a known board state to test the merge and scoring logic
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left to trigger the merge
        game.move(Main.Direction.LEFT);

        // Verify the board state after the merge and the score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int score = game.getScore();

        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should match expected state after merge");
        assertEquals(4, score, "Score should increase by 4 after merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a known board state that should result in a no-op move
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left which is a no-op for this state
        boolean moveResult = game.move(Main.Direction.LEFT);

        // Verify that the board state did not change and no tile was spawned
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int score = game.getScore();

        assertFalse(moveResult, "Move should be a no-op");
        assertTrue(Arrays.deepEquals(expectedBoard, game.getBoard()), "Board should remain unchanged");
        assertEquals(0, score, "Score should remain 0");
    }

    @Test
    public void testWinDetection() {
        // Set a known board state that includes a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won
        boolean isWon = game.isWon();

        assertTrue(isWon, "Game should be won with a 2048 tile present");
    }
}