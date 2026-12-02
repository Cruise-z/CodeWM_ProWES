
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
        assertEquals(Main.Game.INITIAL_TILE_COUNT, nonZeroTilesCount);
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board where one move (LEFT) should result in a single merge and score update
        int[][] boardState = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        assertTrue(game.move(Main.Direction.LEFT));
        boardState = game.getBoard();
        // After moving LEFT, board should be [4, 2, 0, 0] and score should increase by 4
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardState[0]);
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            assertArrayEquals(new int[]{0, 0, 0, 0}, boardState[r]);
        }
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board where one move (LEFT) should result in no changes, hence no spawning
        int[][] boardState = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true);

        assertFalse(game.move(Main.Direction.LEFT));
        boardState = game.getBoard();
        // Board and score should remain unchanged
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardState[0]);
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            assertArrayEquals(new int[]{0, 0, 0, 0}, boardState[r]);
        }
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // Setup a board where one tile has the value 2048, which is a win condition
        int[][] boardState = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false);

        assertTrue(game.isWon());
        assertFalse(game.isLost());
    }
}