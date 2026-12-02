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
        // Main.main(String[] args) is headless and does not leave persistent static state.
        Main.main(new String[0]);

        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;

        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }

        assertEquals(2, nonZeroTilesCount, "After creating a Game, board has exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score is 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should change the board.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "With fixture row [2,2,2,0] and spawn disabled, move LEFT results in row [4,2,0,0].");
        assertEquals(4, game.getScore(), "Score increases by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT is a no-op.");

        assertArrayEquals(fixture, game.getBoard(), "Board unchanged after a no-op move.");
        assertEquals(0, game.getScore(), "Score unchanged after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        game.setBoardFixture(fixture, false);

        assertTrue(game.isWon(), "With a board containing a 2048 tile and spawn disabled, isWon() returns true.");
    }
}