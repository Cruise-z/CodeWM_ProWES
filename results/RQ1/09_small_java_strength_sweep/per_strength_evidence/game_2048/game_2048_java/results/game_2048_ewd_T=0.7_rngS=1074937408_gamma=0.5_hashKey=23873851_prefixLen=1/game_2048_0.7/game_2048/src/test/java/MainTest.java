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
        // Set up a fixture row [2,2,2,0] and disable spawn.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move should have changed the board.");
        assertEquals(4, boardAfterMove[0][0], "First tile in the row should be 4 after merging.");
        assertEquals(2, boardAfterMove[0][1], "Second tile in the row should be 2 after merging.");
        assertEquals(0, boardAfterMove[0][2], "Third tile in the row should be 0 after merging.");
        assertEquals(0, boardAfterMove[0][3], "Fourth tile in the row should be 0 after merging.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture row [2,0,0,0] and enable spawn.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move left and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move should not have changed the board.");
        assertEquals(2, boardAfterMove[0][0], "First tile in the row should remain 2.");
        assertEquals(0, boardAfterMove[0][1], "Second tile in the row should remain 0.");
        assertEquals(0, boardAfterMove[0][2], "Third tile in the row should remain 0.");
        assertEquals(0, boardAfterMove[0][3], "Fourth tile in the row should remain 0.");
        assertEquals(0, scoreAfterMove, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a 2048 tile and disable spawn.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check win condition.
        boolean won = game.isWon();

        assertTrue(won, "Game should be won with a 2048 tile.");
    }
}