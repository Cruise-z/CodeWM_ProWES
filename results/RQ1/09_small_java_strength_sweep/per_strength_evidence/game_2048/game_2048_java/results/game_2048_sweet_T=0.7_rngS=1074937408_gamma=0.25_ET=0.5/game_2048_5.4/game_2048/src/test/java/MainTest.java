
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
        assertFalse(isFull(game.getBoard()));
        assertEquals(0, game.getScore());
        // Verify board has exactly two non-zero tiles
        int nonZeroTiles = countNonZeroTiles(game.getBoard());
        assertEquals(2, nonZeroTiles);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup board state: [2, 2, 2, 0]
        int[][] boardState = new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Execute move: LEFT
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify board state: [4, 2, 0, 0]
        int[][] expectedBoard = new int[][]{{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score was incremented by 4 for single merge event
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup board state: [2, 0, 0, 0]
        int[][] boardState = new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, true);

        // Execute move: LEFT
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board state: [2, 0, 0, 0]
        int[][] expectedBoard = new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score remained 0 and no spawning event
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup board state: board has a 2048 tile
        int[][] boardState = new int[][]{{1024, 1024, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Verify game win due to 2048 tile
        assertTrue(game.isWon());
    }

    private boolean isFull(int[][] board) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}