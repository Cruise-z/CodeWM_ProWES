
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
        // Setup a board where one move (LEFT) should result in a single merge and updated score
        int[][] boardState = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        // Make sure no tiles spawned
        assertFalse(game.move(Main.Direction.LEFT));
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board state after merge and no additional moves/spawn
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score was accumulated correctly due to merge
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in a no-op and updated score
        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true);

        // Make sure no tiles spawned
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board state did not change
        assertArrayEquals(boardState, game.getBoard());

        // Verify score was not changed
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a board where one move (e.g., RIGHT) should result in a 2048 tile
        int[][] boardState = {
                {0, 0, 0, 2048},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        // Verify game reports win condition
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