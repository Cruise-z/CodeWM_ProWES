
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
        // Main.main does not change game state directly; just creating a Game instance to check initial state
        assertNotNull(game);
        assertEquals(0, game.getScore());
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount); // Exactly two non-zero tiles
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a known board state: [2, 2, 2, 0]
        int[][] boardState = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        // Make a move: LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertTrue(moveMade);
        boardState = game.getBoard();
        // Verify board state: [4, 2, 0, 0]
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardState[0]);
        // Verify no additional rows changed
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(0, boardState[r][c]);
            }
        }
        // Verify score increased by 4 (2 + 2 = 4)
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a known board state: [2, 0, 0, 0]
        int[][] boardState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true);

        // Make a move: LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertFalse(moveMade);
        boardState = game.getBoard();
        // Verify board state: [2, 0, 0, 0]
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardState[0]);
        // Verify no additional rows changed
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(0, boardState[r][c]);
            }
        }
        // Verify score unchanged
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a known winning board state: a 2048 tile
        int[][] boardState = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        // Verify game is won
        assertTrue(game.isWon());
    }
}