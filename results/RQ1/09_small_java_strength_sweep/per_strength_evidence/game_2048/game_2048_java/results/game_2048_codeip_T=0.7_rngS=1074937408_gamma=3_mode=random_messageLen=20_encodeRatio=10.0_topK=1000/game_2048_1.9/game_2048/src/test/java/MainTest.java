
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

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

        // Since Main.main doesn't do anything except create a Game instance, we only need to check the initial state of the game
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0");

        // Verify that exactly two tiles are non-zero
        int nonZeroCount = 0;
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Exactly two tiles should be non-zero initially");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a specific board fixture with spawn disabled to test a single merge
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left
        assertTrue(game.move(Main.Direction.LEFT), "Board should have changed after moving left");

        // Verify the resulting board and score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move left is incorrect");

        assertEquals(4, game.getScore(), "Score after single merge should be 4");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Set a specific board fixture with spawn enabled to test a no-op move
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left
        assertFalse(game.move(Main.Direction.LEFT), "Board should not have changed after moving left");

        // Verify the board and score remain unchanged
        assertArrayEquals(boardFixture, game.getBoard(), "Board state after no-op move left should remain unchanged");

        assertEquals(0, game.getScore(), "Score after no-op move should remain 0");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Set a specific board fixture with spawn disabled to test win detection
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}