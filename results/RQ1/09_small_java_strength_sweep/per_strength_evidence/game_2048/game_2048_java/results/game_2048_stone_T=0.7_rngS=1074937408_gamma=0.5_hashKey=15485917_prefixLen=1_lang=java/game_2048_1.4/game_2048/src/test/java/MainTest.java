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
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture row [2, 2, 2, 0] and disable spawn.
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
        int[][] resultingBoard = game.getBoard();
        assertArrayEquals(expectedBoard, resultingBoard, "Board after move LEFT should match expected state.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the move.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture row [2, 0, 0, 0] and enable spawn.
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
        int[][] resultingBoard = game.getBoard();
        assertArrayEquals(expectedBoard, resultingBoard, "Board after no-op move LEFT should remain unchanged.");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture board with a 2048 tile and disable spawn.
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Check if the game is won.
        assertTrue(game.isWon(), "Game should be won if a 2048 tile exists.");
    }
}