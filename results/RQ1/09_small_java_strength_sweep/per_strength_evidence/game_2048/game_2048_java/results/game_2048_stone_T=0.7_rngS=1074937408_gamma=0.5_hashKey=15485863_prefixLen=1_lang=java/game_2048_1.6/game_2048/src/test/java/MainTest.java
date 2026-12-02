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
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0");
        assertEquals(2, countNonZeroTiles(board), "Initial board should have exactly two non-zero tiles");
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

        assertTrue(game.move(Main.Direction.LEFT), "Move LEFT should be successful");
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(new int[]{4, 2, 0, 0}, boardAfterMove[0], "Row after move LEFT should be [4, 2, 0, 0]");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after merging");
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

        assertFalse(game.move(Main.Direction.LEFT), "Move LEFT should be a no-op");
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(new int[]{2, 0, 0, 0}, boardAfterMove[0], "Board should remain unchanged after no-op move");
        assertEquals(0, scoreAfterMove, "Score should remain unchanged after no-op move");
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        assertTrue(game.isWon(), "Game should be won when a 2048 tile exists");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int value : row) {
                if (value != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}