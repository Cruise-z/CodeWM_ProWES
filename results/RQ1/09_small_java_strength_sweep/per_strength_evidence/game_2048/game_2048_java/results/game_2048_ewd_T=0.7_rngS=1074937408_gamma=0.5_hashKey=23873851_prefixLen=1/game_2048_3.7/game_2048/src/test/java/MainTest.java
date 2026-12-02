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

        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        int score = game.getScore();

        // Check score is initialized to 0
        assertEquals(0, score, "Initial score should be 0");

        // Check board is initialized with exactly two non-zero tiles
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial board should contain exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] fixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left
        int[] expectedFirstRow = {4, 2, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "Row after moving left should be [4, 2, 0, 0]");
        
        // Check score after moving left
        assertEquals(4, score, "Score after moving left should increase by 4");
        
        // Check only one tile merges in a move
        int nonZeroTilesCount = 0;
        for (int[] row : boardAfterMove) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Only two tiles should remain after merging once");

        // Check no additional spawn
        boolean spawnHappened = !move(game.getBoard(), boardAfterMove);
        assertFalse(spawnHappened, "No additional tile should be spawned after the move");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        int[][] fixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, true);
        boolean moveResult = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int score = game.getScore();

        // Check board after moving left is unchanged
        int[] expectedFirstRow = {2, 0, 0, 0};
        assertArrayEquals(expectedFirstRow, boardAfterMove[0], "Board should remain unchanged after no-op move left");

        // Check score after moving left is unchanged
        assertEquals(0, score, "Score should remain unchanged after no-op move left");

        // Check no additional spawn
        boolean spawnHappened = !move(game.getBoard(), boardAfterMove);
        assertFalse(spawnHappened, "No additional tile should be spawned after the move");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        int[][] fixture = {
                {1024, 256, 64, 32},
                {16, 8, 4, 2},
                {1, 0, 0, 0},
                {0, 0, 0, 2048} // 2048 tile placed here
        };

        game.setBoardFixture(fixture, false);
        boolean won = game.isWon();

        // Check win detection with a 2048 tile
        assertTrue(won, "isWon() should return true with a 2048 tile present on the board");
    }

    private boolean move(int[][] originalBoard, int[][] updatedBoard) {
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            if (!equals(originalBoard[i], updatedBoard[i])) {
                return true;
            }
        }
        return false;
    }

    private boolean equals(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }

        return true;
    }
}