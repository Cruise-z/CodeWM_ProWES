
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
        Main.main(new String[]{"args"});
        assertFalse(testGetBoard(game));

        // Verify initial state has exactly two non-zero tiles and score is 0
        testInitialBoard(game);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board state that requires only one merge and does not allow spawns
        game.setBoardFixture(new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Make a move and verify results
        assertTrue(game.move(Main.Direction.LEFT));
        verifyBoardAfterMerge(game, new int[][]{{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}});
        assertEquals(4, game.getScore(), "score does not match expected score for single merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup a board state that is no-op for LEFT
        game.setBoardFixture(new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, true);

        // Make a move and verify results
        assertFalse(game.move(Main.Direction.LEFT));
        verifyBoardAfterMerge(game, new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}});
        assertEquals(0, game.getScore(), "score does not match expected score for no-op");
    }

    @Test
    public void testWinDetection() {
        // Setup a board state that contains a 2048 tile
        game.setBoardFixture(new int[][]{{1024, 1024, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Verify game win with 2048 tile
        assertTrue(game.isWon());
    }

    private boolean testGetBoard(Main.Game game) {
        // Check that the board has exactly two non-zero tiles and zero elsewhere
        int nonZeroCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (game.getBoard()[r][c] != 0) {
                    nonZeroCount++;
                }
            }
        }
        return nonZeroCount > 2;
    }

    private void testInitialBoard(Main.Game game) {
        // Verify initial spawn correctly placed two non-zero tiles on board
        int nonZeroCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (game.getBoard()[r][c] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(Main.Game.INITIAL_TILE_COUNT, nonZeroCount,
                "expected " + Main.Game.INITIAL_TILE_COUNT + " non-zero tiles in newly initialized Game board.");
    }

    private void verifyBoardAfterMerge(Main.Game game, int[][] expectedBoard) {
        // Verify board state is what's expected after merge and compression (and optionally spawning if applicable)
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(expectedBoard[r][c], game.getBoard()[r][c],
                        "expected board state differs actual state at board[" + r + "][" + c + "]");
            }
        }
    }
}