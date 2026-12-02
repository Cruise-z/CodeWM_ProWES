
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
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()

        int[][] boardState = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardState, false); // Disable spawn for deterministic results

        // Move left
        boolean moveResult = game.move(Main.Direction.LEFT);

        // Check that the board changed and the expected result matches
        // Expected board after merge is [4,2,0,0]
        // Score should increase by 4
        assertTrue(moveResult, "Move LEFT should have changed the board.");

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after merge.");
        assertEquals(4, game.getScore(), "Score should have increased by 4 after merge.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Setup a board with a known state that is a no-op for LEFT
        // Fixture row [2,0,0,0] with spawn enabled
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A08: move(Direction dir)
        // Test A04: getBoard()
        // Test A05: getScore()

        int[][] boardState = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(boardState, true); // Enable spawn for deterministic results

        // Move left (no change expected)
        boolean moveResult = game.move(Main.Direction.LEFT);

        // Check that the board did NOT change and the score remained 0
        assertFalse(moveResult, "Move LEFT should have been a no-op.");

        // Board and score should remain unchanged
        int[][] expectedBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged for a no-op move.");
        assertEquals(0, game.getScore(), "Score should remain 0 for a no-op move.");
    }

    @Test
    void testWinDetection() {
        // Setup a board with a known winning state (a tile worth 2048)
        // Test A02: new Game()
        // Test A10: setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // Test A06: isWon()

        // Create a board with one 2048 tile
        int[][] boardState = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };

        game.setBoardFixture(boardState, false); // Disable spawn for deterministic results

        // Check that the game is detected as won
        // Test A06: isWon()
        boolean isWon = game.isWon();

        // Verify that the game is indeed won
        assertTrue(isWon, "Game should be detected as won with a 2048 tile.");
    }
}