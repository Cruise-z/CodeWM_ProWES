
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test
        this.game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main does not return anything, so we cannot test it directly
        // but we can check the state of the Game object created by main
        // This test checks that the board has exactly two non-zero tiles and the score is 0.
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
        assertEquals(0, game.getScore(), "The initial score should be 0.");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a known state that allows a single merge to the left
        // without any double merges, and with post-move spawn disabled
        int[][] boardFixture = new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Make a move to the left
        assertTrue(game.move(Main.Direction.LEFT), "The move should have changed the board.");

        // Check the board state after the move
        int[][] boardAfterMove = game.getBoard();
        int[] expectedRow = new int[]{4, 2, 0, 0};
        assertArrayEquals(expectedRow, boardAfterMove[0], "Row should have a single merged tile.");
        for (int r = 1; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(0, boardAfterMove[r][c], "Other rows should remain empty.");
            }
        }

        // Check the score after the move
        assertEquals(4, game.getScore(), "The score should have increased by 4.");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a board fixture with a known state that allows a no-op move
        // with post-move spawn enabled
        int[][] boardFixture = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Make a move to the left (no-op)
        assertFalse(game.move(Main.Direction.LEFT), "The move should have been a no-op and not changed the board.");

        // Check the board state after the move
        int[][] boardAfterMove = game.getBoard();
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                assertEquals(boardFixture[r][c], boardAfterMove[r][c], "No cell should have changed.");
            }
        }

        // Check the score after the move
        assertEquals(0, game.getScore(), "The score should remain unchanged.");
    }

    @Test
    void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a board fixture with a known state that contains a 2048 tile
        // and with post-move spawn disabled
        int[][] boardFixture = new int[][] {
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check that the game has won
        assertTrue(game.isWon(), "The game should have a 2048 tile and thus be in a won state.");
    }
}