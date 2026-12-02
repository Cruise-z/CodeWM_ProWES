
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test
        this.game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not change the state directly, so we focus on Game
        // After creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "The score should be 0 initially.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a single move causes one merge and does not change the board otherwise
        int[][] boardState = new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // Disable spawn after move
        assertFalse(game.isWon(), "The game should not be won yet.");

        // Perform LEFT move
        assertTrue(game.move(Main.Direction.LEFT), "Moving LEFT should result in a change on the board.");

        // Verify board state after move
        boardState = new int[][] {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(boardState[r][c], boardAfterMove[r][c], "Board cell at (" + r + ", " + c + ") has incorrect value.");
            }
        }

        // Verify score after merge
        assertEquals(4, game.getScore(), "The score should have increased by 4 after merging two tiles of value 2.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a move does nothing
        int[][] boardState = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, true); // Enable spawn after move
        assertFalse(game.isWon(), "The game should not be won yet.");

        // Perform LEFT move
        assertFalse(game.move(Main.Direction.LEFT), "Moving LEFT should result in a no-op, hence no change on the board.");

        // Verify board state after no-op move
        boardState = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] boardAfterMove = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(boardState[r][c], boardAfterMove[r][c], "Board cell at (" + r + ", " + c + ") has incorrect value.");
            }
        }

        // Verify score remains unchanged
        assertEquals(0, game.getScore(), "The score should remain 0 since no tiles were merged.");

        // Verify no new tile was spawned
        boardState = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        boardAfterMove = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(boardState[r][c], boardAfterMove[r][c], "No new tile should have been spawned.");
            }
        }
    }

    @Test
    void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where one tile has the winning value (2048)
        int[][] boardState = new int[][] {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardState, false); // Disable spawn after move
        assertFalse(game.isWon(), "The game should not be won just yet.");

        // Perform LEFT move
        assertTrue(game.move(Main.Direction.LEFT), "Moving LEFT should result in a change on the board.");

        // Verify game win condition
        assertTrue(game.isWon(), "The game should now be won with one 2048 tile.");
    }
}