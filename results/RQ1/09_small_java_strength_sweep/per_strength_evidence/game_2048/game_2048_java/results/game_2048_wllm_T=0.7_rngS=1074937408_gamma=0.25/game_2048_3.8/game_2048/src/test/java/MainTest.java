
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test to ensure a clean state
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A02 = new Game()
        // A04 = getBoard()
        // A05 = getScore()

        // Check that the board has exactly two non-zero tiles and the score is 0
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
        assertEquals(0, game.getScore(), "The score should be 0 at the start of the game.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = new Game()
        // A10 = setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = move(Main.Direction dir)
        // A04 = getBoard()
        // A05 = getScore()

        // Set a board where there is a potential for a single merge to the LEFT
        int[][] boardState = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardState[0][0] = 2;
        boardState[0][1] = 2;
        boardState[0][2] = 2;
        boardState[0][3] = 0;

        // Disable spawn to ensure we do not see unexpected tiles after merging
        game.setBoardFixture(boardState, false);

        // Perform a move to the LEFT
        game.move(Main.Direction.LEFT);

        // Check that the board has the expected state: [4,2,0,0]
        boardState = game.getBoard();
        assertEquals(4, boardState[0][0], "First tile should be 4 after merging.");
        assertEquals(2, boardState[0][1], "Second tile should remain 2 after merging.");
        assertEquals(0, boardState[0][2], "Third tile should become 0 after merging.");
        assertEquals(0, boardState[0][3], "Fourth tile should remain 0.");

        // Verify that the score was updated correctly after merging
        assertEquals(4, game.getScore(), "Score should have increased by 4 after merging two tiles of 2.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = new Game()
        // A10 = setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = move(Main.Direction dir)
        // A04 = getBoard()
        // A05 = getScore()

        // Set a board where there is no move to the LEFT
        int[][] boardState = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardState[0][0] = 2;
        boardState[0][1] = 0;
        boardState[0][2] = 0;
        boardState[0][3] = 0;

        // Enable spawn but since there is no move the board state will not change
        game.setBoardFixture(boardState, true);

        // Record the board state before the move
        int[][] beforeMove = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                beforeMove[r][c] = boardState[r][c];
            }
        }

        // Record the current score before the move
        int oldScore = game.getScore();

        // Perform a move to the LEFT
        game.move(Main.Direction.LEFT);

        // Check that the board state has not changed
        boardState = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(beforeMove[r][c], boardState[r][c], "No-op move should not change the board state at [" + r + "][" + c + "].");
            }
        }

        // Check that the score has not changed
        assertEquals(oldScore, game.getScore(), "No-op move should not change the score.");
    }

    @Test
    void testWinDetection() {
        // A02 = new Game()
        // A10 = setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = isWon()

        // Set a board where there is a 2048 tile
        int[][] boardState = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardState[0][0] = 2048;
        boardState[0][1] = 0;
        boardState[0][2] = 0;
        boardState[0][3] = 0;

        // Disable spawn to ensure we do not see unexpected tiles after merging
        game.setBoardFixture(boardState, false);

        // Check that the game has been won
        assertTrue(game.isWon(), "There is a 2048 tile on the board, so the game should have been won.");

        // Verify that the game has not lost (sanity check)
        assertFalse(game.isLost(), "Having a 2048 tile does not mean the game has been lost.");
    }
}