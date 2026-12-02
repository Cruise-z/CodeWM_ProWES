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
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Test that with fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0] and score increases by 4.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 4;
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertTrue(moved, "Move should have resulted in a change.");
        assertArrayEquals(expectedBoard[0], actualBoard[0], "First row should be [4, 2, 0, 0].");
        assertEquals(expectedScore, actualScore, "Score should be 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Test that with fixture row [2,0,0,0] and spawn enabled, move LEFT is a no-op: board unchanged and score unchanged (0).
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int expectedScore = 0;
        int[][] actualBoard = game.getBoard();
        int actualScore = game.getScore();

        assertFalse(moved, "Move should not have resulted in a change.");
        assertArrayEquals(expectedBoard[0], actualBoard[0], "First row should remain [2, 0, 0, 0].");
        assertEquals(expectedScore, actualScore, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // Test that with a board containing a 2048 tile and spawn disabled, isWon() returns true deterministically.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean won = game.isWon();

        assertTrue(won, "Game should be won with a 2048 tile present.");
    }
}