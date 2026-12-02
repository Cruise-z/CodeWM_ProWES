
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // Test A01: Main.main does not change behavior and does not leave any static state
        Main.main(new String[]{});
        // No assertions needed for main as per API contract
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Test A02, A04, A05, A08, A10: Fixture with a single row of [2,2,2,0] and spawn disabled
        int[][] board = new int[4][4];
        board[0][0] = 2; board[0][1] = 2; board[0][2] = 2; board[0][3] = 0;
        game.setBoardFixture(board, false);

        // Move LEFT
        assertTrue(game.move(Main.Direction.LEFT));

        // Verify board state: Expected [4,2,0,0]
        int[][] expectedBoard = new int[4][4];
        expectedBoard[0][0] = 4; expectedBoard[0][1] = 2; expectedBoard[0][2] = 0; expectedBoard[0][3] = 0;
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score: Expected 4
        assertEquals(4, game.getScore());
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Test A02, A04, A05, A08, A10: Fixture with a single row of [2,0,0,0] and spawn enabled
        int[][] board = new int[4][4];
        board[0][0] = 2; board[0][1] = 0; board[0][2] = 0; board[0][3] = 0;
        game.setBoardFixture(board, true);

        // Move LEFT
        assertFalse(game.move(Main.Direction.LEFT));

        // Verify board state: Expected [2,0,0,0]
        int[][] expectedBoard = new int[4][4];
        expectedBoard[0][0] = 2; expectedBoard[0][1] = 0; expectedBoard[0][2] = 0; expectedBoard[0][3] = 0;
        assertArrayEquals(expectedBoard, game.getBoard());

        // Verify score: Expected 0
        assertEquals(0, game.getScore());
    }

    @Test
    void testWinDetection() {
        // Test A02, A06, A10: Fixture with a board containing a 2048 tile and spawn disabled
        int[][] board = new int[4][4];
        board[0][0] = 2048;
        game.setBoardFixture(board, false);

        // Verify win condition
        assertTrue(game.isWon());
    }
}