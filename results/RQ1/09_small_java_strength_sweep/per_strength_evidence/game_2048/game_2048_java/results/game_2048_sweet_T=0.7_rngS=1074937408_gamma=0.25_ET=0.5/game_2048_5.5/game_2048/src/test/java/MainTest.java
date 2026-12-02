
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
        // Setup board for left merge without spawn
        int[][] boardState = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        // Make sure we do not change spawn behavior
        assertFalse(game.move(Main.Direction.LEFT) == false); // This test checks for true, i.e., board changes.
        // Verify board state has exactly one double merge result in first row, others zero
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify Score accumulation correctly based on merged values
        assertEquals(4, game.getScore(), "score was incorrect after merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup board for left merge without spawn which is no-op for single 2
        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true);

        // Make sure we do not change spawn behavior
        assertFalse(game.move(Main.Direction.LEFT) == true); // This test checks for false, i.e., board changes.
        // Verify board state is intact after no-op left merge and does not change even spawn enabled
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify Score accumulation does not change for no-op merge and does not change even spawn enabled
        assertEquals(0, game.getScore(), "score was incorrect after no-op merge");
    }

    @Test
    public void testWinDetection() {
        // Setup board for win with 2048
        int[][] boardState = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardState, false);

        // Verify game reports win with 2048 value on board
        assertTrue(game.isWon());
    }

    /* Support Methods */

    private boolean isGameStateEmpty(int[][] board) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }
}