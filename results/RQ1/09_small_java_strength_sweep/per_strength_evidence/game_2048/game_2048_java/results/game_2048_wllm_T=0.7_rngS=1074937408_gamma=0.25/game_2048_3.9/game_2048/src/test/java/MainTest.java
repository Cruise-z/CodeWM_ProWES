
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        this.game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not return anything, we just need to check the state of the Game
        Main.main(new String[]{});

        // Check that the board has exactly two non-zero tiles and score is 0.
        int[][] board = this.game.getBoard();
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                    // Values can be 2 or 4, we do not care about the exact values
                    assertTrue(board[r][c] == 2 || board[r][c] == 4);
                }
            }
        }
        assertEquals(2, nonZeroTileCount);
        assertEquals(0, this.game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a left move would result in a single merge and no additional spawn
        this.game.setBoardFixture(new int[][]{{2, 2, 2, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Make sure there were no tiles spawned
        assertFalse(this.game.move(Main.Direction.LEFT));

        // Check the expected state: row is [4,2,0,0] and score is increased by 4
        int[][] board = this.game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (r == 0) {
                    // Check the expected state of the first row only
                    if (c == 0 || c == 1) {
                        assertEquals(((c == 0) ? 4 : 2), board[r][c]);
                    } else {
                        assertEquals(0, board[r][c]);
                    }
                } else {
                    // Check that the rest of the board is empty
                    assertEquals(0, board[r][c]);
                }
            }
        }
        assertEquals(4, this.game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a left move would not change the board
        this.game.setBoardFixture(new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Make sure there were no tiles spawned
        assertFalse(this.game.move(Main.Direction.LEFT));

        // Check that the board state did not change and score remained 0
        int[][] board = this.game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (r == 0 && c == 0) {
                    // Check that the expected top-left cell is 2
                    assertEquals(2, board[r][c]);
                } else {
                    // Check that the rest of the board is empty
                    assertEquals(0, board[r][c]);
                }
            }
        }
        assertEquals(0, this.game.getScore());
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where there is a 2048 tile
        this.game.setBoardFixture(new int[][]{{2048, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, false);

        // Check that the game has been won
        assertTrue(this.game.isWon());
    }
}