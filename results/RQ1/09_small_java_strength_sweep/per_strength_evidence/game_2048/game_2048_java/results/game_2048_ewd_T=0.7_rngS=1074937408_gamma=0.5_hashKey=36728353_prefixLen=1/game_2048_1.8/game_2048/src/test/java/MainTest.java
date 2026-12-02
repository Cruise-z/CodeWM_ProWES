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
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move should change the board.");
        assertArrayEquals(
                new int[][]{{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}},
                boardAfterMove,
                "After moving LEFT, the board should be [4, 2, 0, 0] in the first row."
        );
        assertEquals(4, scoreAfterMove, "Score should increase by 4 due to merging.");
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
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move should be a no-op.");
        assertArrayEquals(
                new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}},
                boardAfterMove,
                "Board should remain unchanged after a no-op move."
        );
        assertEquals(0, scoreAfterMove, "Score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a board containing a 2048 tile and disable spawning.
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        boolean isWon = game.isWon();

        assertTrue(isWon, "Game should be won when a 2048 tile is present.");
    }
}