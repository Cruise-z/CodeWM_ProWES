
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

        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moveResult, "The move should have changed the board.");
        assertEquals(4, boardAfterMove[0][0], "First cell in the first row should be 4.");
        assertEquals(2, boardAfterMove[0][1], "Second cell in the first row should be 2.");
        assertEquals(0, boardAfterMove[0][2], "Third cell in the first row should be 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell in the first row should be 0.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4.");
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

        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moveResult, "The move should not have changed the board.");
        assertEquals(2, boardAfterMove[0][0], "First cell in the first row should remain 2.");
        assertEquals(0, boardAfterMove[0][1], "Second cell in the first row should remain 0.");
        assertEquals(0, boardAfterMove[0][2], "Third cell in the first row should remain 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth cell in the first row should remain 0.");
        assertEquals(0, scoreAfterMove, "Score should remain 0.");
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

        boolean winResult = game.isWon();

        assertTrue(winResult, "The game should be won with a 2048 tile on the board.");
    }
}