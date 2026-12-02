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
        // Test that after creating a Game, the board has exactly two non-zero tiles and score is 0.
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int tile : row) {
                if (tile != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture row [2,2,2,0] and disable spawn.
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move LEFT and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "Move should have changed the board.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board state after move LEFT should be [4,2,0,0] in the first row.");

        assertEquals(4, game.getScore(), "Score should increase by 4 after the move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture row [2,0,0,0] and enable spawn.
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move LEFT and check the result.
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move should not have changed the board.");

        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        int[][] actualBoard = game.getBoard();
        assertArrayEquals(expectedBoard, actualBoard, "Board state after move LEFT should remain [2,0,0,0] in the first row.");

        assertEquals(0, game.getScore(), "Score should remain 0 after the no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check win condition.
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present.");
    }
}