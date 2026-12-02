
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
        // Main.main does not change game state directly; just creating a Game
        Main.main(new String[]{});
        assertFalse(isGameStateEmpty(game.getBoard()));
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where one move (LEFT) should result in a single merge and score increase
        int[][] boardState = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // Disable spawn for deterministic testing
        assertTrue(game.move(Main.Direction.LEFT));

        int[][] expectedState = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedState, game.getBoard());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in no action, hence no spawn
        int[][] boardState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // Enable spawn but expect no action

        assertFalse(game.move(Main.Direction.LEFT));
        assertArrayEquals(boardState, game.getBoard()); // No change in board state
        assertEquals(0, game.getScore()); // No change in score
    }

    @Test
    public void testWinDetection() {
        // Setup a board that contains a 2048 tile
        int[][] boardState = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // Disable spawn for deterministic testing
        assertTrue(game.isWon());
    }

    private boolean isGameStateEmpty(int[][] board) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private void assertArrayEquals(int[][] expected, int[][] actual) {
        for (int r = 0; r < expected.length; r++) {
            assertArrayEquals(expected[r], actual[r]);
        }
    }
}