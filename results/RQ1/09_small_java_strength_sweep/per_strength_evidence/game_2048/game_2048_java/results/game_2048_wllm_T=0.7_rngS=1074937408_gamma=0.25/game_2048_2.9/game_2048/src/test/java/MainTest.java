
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
        assertEquals(0, score, "The score should be 0 at the start of the game.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Setup a board with a known state
        // Fixture row [2,2,2,0] with spawn disabled
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Make a move to the LEFT
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Main.Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify the result
        assertTrue(moveResult, "The move should have resulted in a change to the board.");
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, boardAfterMove, "The board after moving LEFT should match the expected state.");
        assertEquals(4, scoreAfterMove, "The score should have increased by 4 after merging the tiles.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Setup a board with a known state
        // Fixture row [2,0,0,0] with spawn enabled
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Make a move to the LEFT
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Main.Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        // Verify the result
        assertFalse(moveResult, "The move should have been a no-op and not change the board.");
        assertArrayEquals(fixtureBoard, boardAfterMove, "The board after a no-op move should remain unchanged.");
        assertEquals(0, scoreAfterMove, "The score should remain unchanged after a no-op move.");
    }

    @Test
    void testWinDetection() {
        // Setup a board with a known state that contains a 2048 tile
        // With a board containing a 2048 tile and spawn disabled
        int[][] fixtureBoard = {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A06: isWon()
        boolean isWon = game.isWon();

        // Verify the result
        assertTrue(isWon, "The game should be recognized as won with a 2048 tile present.");
    }
}