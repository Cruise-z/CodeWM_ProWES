
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game for each test
        game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroCount = 0;
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Board should have exactly two non-zero tiles initially");
        assertEquals(0, game.getScore(), "Score should be 0 initially");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Set a specific board fixture and disable spawn
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after moving left");

        // Verify board and score
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after single merge");
        assertEquals(4, game.getScore(), "Score should increase by 4 after single merge");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Set a specific board fixture and enable spawn
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left
        assertFalse(game.move(Main.Direction.LEFT), "Board should not change after no-op move");

        // Verify board and score remain unchanged
        assertArrayEquals(boardFixture, game.getBoard(), "Board should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");
    }

    @Test
    void testWinDetection() {
        // Set a specific board fixture with a 2048 tile and disable spawn
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check if the game is won
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}