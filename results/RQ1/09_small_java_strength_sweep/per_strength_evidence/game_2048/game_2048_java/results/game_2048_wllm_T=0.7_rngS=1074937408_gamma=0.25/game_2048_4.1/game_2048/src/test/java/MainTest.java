
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        Main.main(new String[]{});
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertNotNull(board);
        assertEquals(4, board.length);
        for (int r = 0; r < board.length; r++) {
            assertEquals(4, board[r].length);
        }
        int nonZeroCount = countNonZeroCells(board);
        assertEquals(2, nonZeroCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] boardState = new int[4][4];
        boardState[0][0] = 2;
        boardState[0][1] = 2;
        boardState[0][2] = 2;
        boardState[0][3] = 0;

        game.setBoardFixture(boardState, false);

        assertTrue(game.move(Main.Direction.LEFT));
        boardState[0][0] = 4;
        boardState[0][1] = 2;
        boardState[0][2] = 0;
        boardState[0][3] = 0;

        checkBoardEquals(boardState, game.getBoard());

        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] boardState = new int[4][4];
        boardState[0][0] = 2;
        boardState[0][1] = 0;
        boardState[0][2] = 0;
        boardState[0][3] = 0;

        game.setBoardFixture(boardState, true);

        assertFalse(game.move(Main.Direction.LEFT));
        checkBoardEquals(boardState, game.getBoard());

        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] boardState = new int[4][4];
        boardState[0][0] = 2048;
        boardState[0][1] = 0;
        boardState[0][2] = 0;
        boardState[0][3] = 0;

        game.setBoardFixture(boardState, false);

        assertTrue(game.isWon());
    }

    private int countNonZeroCells(int[][] board) {
        int count = 0;
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] != 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void checkBoardEquals(int[][] expected, int[][] actual) {
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(expected[r][c], actual[r][c]);
            }
        }
    }
}