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
        // Main.main(String[] args) is a thin entrypoint, so we just ensure the Game is correctly initialized
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles initially.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Setup fixture with row [2, 2, 2, 0]
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertTrue(moved, "Move should have been successful.");
        assertArrayEquals(expectedBoard[0], board[0], "First row should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, score, "Score should increase by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Setup fixture with row [2, 0, 0, 0]
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertFalse(moved, "Move should have been a no-op.");
        assertArrayEquals(expectedBoard[0], board[0], "First row should remain [2, 0, 0, 0] after moving left.");
        assertEquals(0, score, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // Setup fixture with a 2048 tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean won = game.isWon();
        assertTrue(won, "Game should be won with a 2048 tile on the board.");
    }
}