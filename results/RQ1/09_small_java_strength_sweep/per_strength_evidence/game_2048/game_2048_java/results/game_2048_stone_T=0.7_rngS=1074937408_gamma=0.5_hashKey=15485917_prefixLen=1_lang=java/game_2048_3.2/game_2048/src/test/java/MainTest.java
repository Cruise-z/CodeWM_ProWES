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
        Main.Game testGame = new Main.Game();
        int[][] board = testGame.getBoard();
        int nonZeroCount = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroCount++;
                }
            }
        }
        assertEquals(2, nonZeroCount, "Initial board should have exactly two non-zero tiles.");
        assertEquals(0, testGame.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);
        boolean moved = game.move(Main.Direction.LEFT);
        assertTrue(moved, "Move should have changed the board.");

        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        assertArrayEquals(expectedBoard, game.getBoard(), "Board state after move is incorrect.");
        assertEquals(4, game.getScore(), "Score should have increased by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);
        boolean moved = game.move(Main.Direction.LEFT);
        assertFalse(moved, "Move should be a no-op.");

        assertArrayEquals(fixtureBoard, game.getBoard(), "Board state should remain unchanged.");
        assertEquals(0, game.getScore(), "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(fixtureBoard, false);
        assertTrue(game.isWon(), "Game should be won due to a 2048 tile.");
    }
}