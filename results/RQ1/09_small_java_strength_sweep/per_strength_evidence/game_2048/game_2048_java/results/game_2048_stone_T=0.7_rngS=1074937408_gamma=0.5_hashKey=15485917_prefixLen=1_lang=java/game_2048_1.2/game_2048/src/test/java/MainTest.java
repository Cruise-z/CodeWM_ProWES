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
        // Set a fixture with a row [2, 2, 2, 0] and disable spawn.
        int[][] fixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "Move should change the board.");

        // Expected board after move: [4, 2, 0, 0]
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move is incorrect.");

        // Score should increase by 4.
        assertEquals(4, game.getScore(), "Score should increase by 4 after a single merge.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture with a row [2, 0, 0, 0] and enable spawn.
        int[][] fixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, true);

        // Move left.
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move should be a no-op.");

        // Expected board after move: [2, 0, 0, 0]
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after no-op move should remain unchanged.");

        // Score should remain 0.
        assertEquals(0, game.getScore(), "Score should remain 0 after a no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture with a 2048 tile and disable spawn.
        int[][] fixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixture, false);

        // Check win condition.
        assertTrue(game.isWon(), "Should detect win condition with a 2048 tile.");
    }
}