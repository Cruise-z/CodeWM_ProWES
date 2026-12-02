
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
        Main.Game initialStateGame = new Main.Game();

        int[][] board = initialStateGame.getBoard();
        int score = initialStateGame.getScore();

        // Verify board has exactly two non-zero tiles and score is 0
        int nonZeroTileCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board with a row that can be merged into [4,2,0,0]
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn for deterministic results

        // Move left
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertTrue(moveMade, "Move should have made changes to the board.");

        // Verify board state is [4,2,0,0] and score is increased by 4
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify board state is [4,2,0,0]
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "Row should have been merged into [4,2,0,0]");
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            assertArrayEquals(new int[]{0, 0, 0, 0}, boardAfterMove[r], "Other rows should remain empty.");
        }

        // Verify score is increased by 4
        assertEquals(4, scoreAfterMove, "Score after merging [2,2,2,0] -> [4,2,0,0] should be 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where no move should change the board
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, true); // Enable spawn but expect no spawn on no-op

        // Move left (no change expected)
        boolean moveMade = game.move(Main.Direction.LEFT);
        assertFalse(moveMade, "Move should have been a no-op, no changes expected.");

        // Verify board state is [2,0,0,0] and score is unchanged
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify board state is [2,0,0,0]
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "Row should remain [2,0,0,0]");
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            assertArrayEquals(new int[]{0, 0, 0, 0}, boardAfterMove[r], "Other rows should remain empty.");
        }

        // Verify score is unchanged
        assertEquals(0, scoreAfterMove, "Score after no-op should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where there is a 2048 tile
        int[][] boardFixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardFixture, false); // Disable spawn for deterministic results

        // Check if game is won
        boolean isWon = game.isWon();
        assertTrue(isWon, "Game should be won with 2048 tile present.");
    }
}