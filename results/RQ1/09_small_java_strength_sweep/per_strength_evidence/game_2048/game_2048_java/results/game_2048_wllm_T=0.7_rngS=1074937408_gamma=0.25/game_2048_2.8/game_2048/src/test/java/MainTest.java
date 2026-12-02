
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
        // Test A01: Main.main(String[] args)
        Main.main(new String[0]);
        
        // Test A02: new Game()
        // Test A04: getBoard()
        // Test A05: getScore()
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Verify board has exactly two non-zero tiles and score is 0
        int nonZeroTilesCount = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (board[r][c] != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "The score should be 0 initially.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a known board state where a left move causes a single merge and does not increase the board size
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Main.Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()
        int[][] boardFixture = new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Perform move LEFT
        boolean moveResult = game.move(Main.Direction.LEFT);
        boardFixture = game.getBoard();
        int score = game.getScore();

        // Verify the expected result after the move
        assertTrue(moveResult, "The move should have changed the board.");
        assertEquals(4, boardFixture[0][0], "First cell in the first row should be 4 after merging.");
        assertEquals(2, boardFixture[0][1], "Second cell in the first row should be 2 after merging.");
        assertEquals(0, boardFixture[0][2], "Third cell in the first row should be 0 after merging.");
        assertEquals(0, boardFixture[0][3], "Fourth cell in the first row should be 0 after merging.");
        assertEquals(4, score, "The score should have increased by 4 after merging.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Set a fixture with a known board state where a left move causes no change
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Main.Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()
        int[][] boardFixture = new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Perform move LEFT
        boolean moveResult = game.move(Main.Direction.LEFT);
        boardFixture = game.getBoard();
        int score = game.getScore();

        // Verify the expected result after the move
        assertFalse(moveResult, "The move should have been a no-op.");
        assertEquals(2, boardFixture[0][0], "First cell in the first row should remain 2 after no-op.");
        assertEquals(0, boardFixture[0][1], "Second cell in the first row should remain 0 after no-op.");
        assertEquals(0, boardFixture[0][2], "Third cell in the first row should remain 0 after no-op.");
        assertEquals(0, boardFixture[0][3], "Fourth cell in the first row should remain 0 after no-op.");
        assertEquals(0, score, "The score should remain 0 after no-op.");
    }

    @Test
    void testWinDetection() {
        // Set a fixture with a known board state that contains a 2048 tile
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A06: isWon()
        int[][] boardFixture = new int[][]{
            {1024, 1024, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check the win condition
        boolean isWon = game.isWon();

        // Verify the expected result
        assertTrue(isWon, "The game should be in a won state with a 2048 tile.");
    }
}