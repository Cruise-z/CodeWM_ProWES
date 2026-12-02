
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        assertFalse(anyTileIs2048(game.getBoard()), "No tile should be 2048 initially.");
        assertFalse(isFull(game.getBoard()), "There should be free cells initially.");
        assertEquals(0, game.getScore(), "Score should be 0 initially.");
        // Verify board has exactly two non-zero tiles
        long nonZeroCells = countNonZeroCells(game.getBoard());
        assertEquals(2, nonZeroCells, "There should be exactly two non-zero tiles initially.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup board for single merge and scoring without spawn
        int[][] boardState = new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Execute a move and capture state before and after
        assertTrue(game.move(Main.Direction.LEFT));
        boardState = game.getBoard();        
        assertFalse(anyTileIs2048(boardState), "No tile should be 2048 initially with just one move.");
        assertFalse(isFull(boardState), "There should be free cells after merge without spawn.");
        assertEquals(4, game.getScore(), "Score should have increased by 4.");
        // Verify board state is [4, 2, 0, 0]
        verifyRowEquals(boardState[0], new int[]{4, 2, 0, 0});
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup board for non-op merge and scoring without spawn
        int[][] boardState = new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, true);

        // Execute a move and capture state before and after
        assertFalse(game.move(Main.Direction.LEFT));
        boardState = game.getBoard();        
        assertFalse(anyTileIs2048(boardState), "No tile should be 2048 initially with just one move.");
        assertFalse(isFull(boardState), "There should be free cells after no-op merge without spawn.");
        assertEquals(0, game.getScore(), "Score should remain 0.");
        // Verify board state is [2, 0, 0, 0]: unchanged
        verifyRowEquals(boardState[0], new int[]{2, 0, 0, 0});
    }

    @Test
    public void testWinDetection() {
        // Setup board for detecting win with 2048 tile
        int[][] boardState = new int[][]{{1024, 1024, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        game.setBoardFixture(boardState, false);

        // Execute a move and capture state before and after
        assertTrue(game.move(Main.Direction.LEFT));
        boardState = game.getBoard();        
        assertTrue(anyTileIs2048(boardState), "There should be a 2048 tile.");
        assertFalse(isFull(boardState), "There should be free cells after merge without spawn.");
        assertEquals(2048, game.getScore(), "Score should have increased by 2048.");
        // Verify board state is [2048, 0, 0, 0]
        verifyRowEquals(boardState[0], new int[]{2048, 0, 0, 0});
    }

    private boolean anyTileIs2048(int[][] board) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] == 2048) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isFull(int[][] board) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    private long countNonZeroCells(int[][] board) {
        long count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void verifyRowEquals(int[] row, int[] expected) {
        for (int i = 0; i < row.length; i++) {
            assertEquals(expected[i], row[i]);
        }
    }
}