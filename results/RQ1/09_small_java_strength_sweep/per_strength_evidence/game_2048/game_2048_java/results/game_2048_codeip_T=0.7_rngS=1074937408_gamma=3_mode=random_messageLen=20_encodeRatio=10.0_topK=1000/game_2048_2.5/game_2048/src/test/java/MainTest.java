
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
        int tileCount = 0;
        for (int i = 0; i < Main.Game.BOARD_SIZE; i++) {
            for (int j = 0; j < Main.Game.BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    tileCount++;
                }
            }
        }
        assertEquals(2, tileCount, "Board should have exactly two non-zero tiles initially");
        assertEquals(0, game.getScore(), "Score should be 0 initially");
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // Create a fixture with row [2,2,2,0] and spawn disabled
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Move left
        assertTrue(game.move(Main.Direction.LEFT), "Board should change after moving left");

        // Expected board after move left: [4, 2, 0, 0]
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should match expected state after move left");

        // Check score increased by 4
        assertEquals(4, game.getScore(), "Score should increase by 4 after merge");
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // Create a fixture with row [2,0,0,0] and spawn enabled
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        // Move left
        assertFalse(game.move(Main.Direction.LEFT), "Board should not change after moving left");

        // Expected board after move left: [2, 0, 0, 0]
        int[][] expectedBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board should remain unchanged after no-op move");

        // Check score remains 0
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move");

        // Check no spawn occurred
        expectedBoard[0][1] = 2; // Assuming deterministic spawn places 2 at position (0,1)
        assertNotEquals(expectedBoard, game.getBoard(), "Board should not have a new tile spawned after no-op move");
    }

    @Test
    void testWinDetection() {
        // Create a fixture with a 2048 tile and spawn disabled
        int[][] boardFixture = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        // Check win condition
        assertTrue(game.isWon(), "Game should be won with a 2048 tile present");
    }
}