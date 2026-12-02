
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
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not return anything, so we focus on the state of the Game object created
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify that the board has exactly two non-zero tiles and the score is 0
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "The initial score should be 0.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a known state that allows for merging
        int[][] boardFixture = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardFixture[0][0] = 2;
        boardFixture[0][1] = 2;
        boardFixture[0][2] = 2; // This should result in a merge to 4 and leave 2
        boardFixture[0][3] = 0; // This cell will remain empty

        // Disable spawn to ensure that the test doesn't introduce randomness
        game.setBoardFixture(boardFixture, false);

        // Make a move to the LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify that the board has the expected state after merging
        // The expected board state is [4, 2, 0, 0]
        int[][] expectedBoard = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        expectedBoard[0][0] = 4;
        expectedBoard[0][1] = 2;
        expectedBoard[0][2] = 0;
        expectedBoard[0][3] = 0;

        assertTrue(moveMade, "A move should have been made.");
        assertArrayEquals(expectedBoard, boardAfterMove, "The board state after the move is incorrect.");
        assertEquals(4, scoreAfterMove, "The score should have increased by 4 after merging two tiles of value 2.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a known state that allows for merging
        int[][] boardFixture = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardFixture[0][0] = 2;
        boardFixture[0][1] = 0;
        boardFixture[0][2] = 0; // This cell will remain empty
        boardFixture[0][3] = 0; // This cell will remain empty

        // Enable spawn to ensure that the test checks for no spawning on no-op
        game.setBoardFixture(boardFixture, true);

        // Make a move to the LEFT
        boolean moveMade = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify that the board has the expected state (no change)
        // The expected board state is [2, 0, 0, 0]
        int[][] expectedBoard = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        expectedBoard[0][0] = 2;
        expectedBoard[0][1] = 0;
        expectedBoard[0][2] = 0;
        expectedBoard[0][3] = 0;

        assertFalse(moveMade, "No move should have been made as the board state is unchanged.");
        assertArrayEquals(expectedBoard, boardAfterMove, "The board state after the move should remain unchanged.");
        assertEquals(0, scoreAfterMove, "The score should remain 0 as no tiles were merged.");
    }

    @Test
    void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a board fixture with a known state that includes a 2048 tile
        int[][] boardFixture = new int[Main.Game.BOARD_SIZE][Main.Game.BOARD_SIZE];
        boardFixture[0][0] = 2048;
        boardFixture[0][1] = 0; // This cell will remain empty
        boardFixture[0][2] = 0; // This cell will remain empty
        boardFixture[0][3] = 0; // This cell will remain empty

        // Disable spawn to ensure that the test doesn't introduce randomness
        game.setBoardFixture(boardFixture, false);

        // Check the win condition
        boolean isWon = game.isWon();

        // Verify that the game reports being won
        assertTrue(isWon, "The game should be in a won state because a 2048 tile exists.");
    }
}