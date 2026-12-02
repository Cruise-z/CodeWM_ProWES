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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        int score = game.getScore();

        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup fixture with row [2, 2, 2, 0] and disable spawn.
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and check the result.
        game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(areBoardsEqual(expectedBoard, actualBoard), "Board state after moving left should match expected board.");
        assertEquals(4, score, "Score should increase by 4 after merging.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup fixture with row [2, 0, 0, 0] and enable spawn.
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and check the result.
        boolean boardChanged = game.move(Main.Direction.LEFT);
        int[][] actualBoard = game.getBoard();
        int score = game.getScore();

        assertFalse(boardChanged, "No-op move should not change the board.");
        assertTrue(areBoardsEqual(fixtureBoard, actualBoard), "Board should remain unchanged after a no-op move.");
        assertEquals(0, score, "Score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Setup fixture with a tile value of 2048 and disable spawn.
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won.
        boolean isWon = game.isWon();

        assertTrue(isWon, "Game should be won when a tile reaches 2048.");
    }

    private boolean areBoardsEqual(int[][] board1, int[][] board2) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board1[i][j] != board2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}