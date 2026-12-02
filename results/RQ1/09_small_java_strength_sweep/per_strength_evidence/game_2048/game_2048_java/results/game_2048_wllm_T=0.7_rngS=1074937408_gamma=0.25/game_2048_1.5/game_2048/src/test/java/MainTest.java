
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

        // Assert that the board has exactly two non-zero tiles and score is 0
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles");
        assertEquals(0, score, "Score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single move should result in a merge and score increase
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing

        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Assert that the board has the expected state after the move
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertTrue(moveResult, "Move should have changed the board");
        assertArrayEquals(expectedBoard, boardAfterMove, "Board should match expected state after merge");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 due to merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where a move should result in no change
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic testing

        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Assert that the board and score remain unchanged
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertFalse(moveResult, "Move should not have changed the board");
        assertArrayEquals(expectedBoard, boardAfterMove, "Board should remain unchanged");
        assertEquals(0, scoreAfterMove, "Score should remain unchanged");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture where a win condition is met
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic testing

        boolean isWon = game.isWon();

        // Assert that the game reports a win condition
        assertTrue(isWon, "Game should report a win with a 2048 tile present");
    }
}