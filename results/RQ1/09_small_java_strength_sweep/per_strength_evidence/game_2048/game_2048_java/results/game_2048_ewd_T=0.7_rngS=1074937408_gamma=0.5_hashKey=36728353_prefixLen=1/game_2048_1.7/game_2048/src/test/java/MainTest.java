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
        // Main.main should construct a Game and return immediately.
        // We cannot directly test Main.main, but we can verify the initial state of Game.
        int[][] board = game.getBoard();
        int score = game.getScore();

        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture with a single row having [2, 2, 2, 0] and disable spawning.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertTrue(moved, "Move LEFT should change the board.");
        assertEquals(4, afterMoveBoard[0][0], "First cell should be 4 after merging.");
        assertEquals(2, afterMoveBoard[0][1], "Second cell should be 2 after merging.");
        assertEquals(0, afterMoveBoard[0][2], "Third cell should be 0 after merging.");
        assertEquals(0, afterMoveBoard[0][3], "Fourth cell should be 0 after merging.");
        assertEquals(4, score, "Score should increase by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a single row having [2, 0, 0, 0] and enable spawning.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        boolean moved = game.move(Main.Direction.LEFT);
        int[][] afterMoveBoard = game.getBoard();
        int score = game.getScore();

        assertFalse(moved, "Move LEFT should be a no-op.");
        assertEquals(2, afterMoveBoard[0][0], "First cell should remain 2.");
        assertEquals(0, afterMoveBoard[0][1], "Second cell should remain 0.");
        assertEquals(0, afterMoveBoard[0][2], "Third cell should remain 0.");
        assertEquals(0, afterMoveBoard[0][3], "Fourth cell should remain 0.");
        assertEquals(0, score, "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a single tile value of 2048 and disable spawning.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean won = game.isWon();

        assertTrue(won, "Game should be won with a tile value of 2048.");
    }
}