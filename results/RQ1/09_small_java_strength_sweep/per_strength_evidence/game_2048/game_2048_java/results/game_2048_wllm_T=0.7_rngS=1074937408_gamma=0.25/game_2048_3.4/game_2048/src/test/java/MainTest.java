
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

        // Set a board fixture with a row that allows a single merge to occur and disable spawn
        int[][] boardFixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left, which should result in a merge and score update
        game.move(Main.Direction.LEFT);
        boardFixture = new int[][] {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Verify the board state after the move
        assertArrayEquals(boardFixture, game.getBoard(), "The board state is incorrect after merging.");

        // Verify the score was updated correctly due to the merge
        assertEquals(4, game.getScore(), "The score should have increased by 4 after merging.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = new Game()
        // A10 = setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = move(Main.Direction dir)
        // A04 = getBoard()
        // A05 = getScore()

        // Set a board fixture where no tiles can move and enable spawn
        int[][] boardFixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left, which is a no-op and should not change the board or spawn a new tile
        game.move(Main.Direction.LEFT);
        boardFixture = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Verify the board state did not change after the no-op move
        assertArrayEquals(boardFixture, game.getBoard(), "The board state should remain unchanged for a no-op move.");

        // Verify the score remained 0 since no tiles merged
        assertEquals(0, game.getScore(), "The score should remain 0 for a no-op move.");
    }

    @Test
    void testWinDetection() {
        // A02 = new Game()
        // A10 = setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = isWon()

        // Set a board fixture with a 2048 tile and disable spawn
        int[][] boardFixture = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardFixture, false);

        // Verify that the game reports winning when a 2048 tile is present
        assertTrue(game.isWon(), "The game should detect a 2048 tile as a win condition.");
    }
}