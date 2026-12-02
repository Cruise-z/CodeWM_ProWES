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
        // Main.main(String[] args) is a thin, headless entrypoint that constructs a deterministic Game and returns immediately.
        // We cannot directly test Main.main, but we can verify the state of a newly created Game object.
        int[][] board = game.getBoard();
        int score = game.getScore();

        // Board has exactly two non-zero tiles and score is 0.
        int nonZeroTileCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }

        assertEquals(2, nonZeroTileCount, "Board should have exactly two non-zero tiles.");
        assertEquals(0, score, "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a row [2,2,2,0] and disable spawn.
        int[][] fixture = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move LEFT and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertTrue(moved, "Move should change the board.");
        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "Row should be [4, 2, 0, 0] after moving LEFT.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after moving LEFT.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a row [2,0,0,0] and enable spawn.
        int[][] fixture = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move LEFT and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertFalse(moved, "Move should be a no-op.");
        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "Board should remain unchanged after a no-op move.");
        assertEquals(0, scoreAfterMove, "Score should remain unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a 2048 tile and disable spawn.
        int[][] fixture = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check win detection.
        boolean won = game.isWon();

        assertTrue(won, "Game should be won when a 2048 tile exists.");
    }
}