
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
        // Test that after creating a Game, board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTilesCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTilesCount++;
                }
            }
        }
        assertEquals(2, nonZeroTilesCount, "Initial board should have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be 0");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set a fixture where a single merge is possible without double merging and spawn is disabled
        int[][] fixtureBoard = new int[][] {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should result in a change");
        
        int[][] expectedBoard = new int[][] {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "After move LEFT, board should match expected state");
        assertEquals(4, game.getScore(), "Score should increase by 4 after the merge");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set a fixture where no move changes the board and spawn is enabled
        int[][] fixtureBoard = new int[][] {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");

        assertArrayEquals(fixtureBoard, game.getBoard(), "Board should remain unchanged after no-op move");
        assertEquals(0, game.getScore(), "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        // Set a fixture where a tile is 2048 and spawn is disabled
        int[][] fixtureBoard = new int[][] {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "isWon() should return true when a 2048 tile is present");
    }
}