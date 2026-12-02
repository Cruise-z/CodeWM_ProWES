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

        int tileCount = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (board[row][col] != 0) {
                    tileCount++;
                }
            }
        }

        assertEquals(2, tileCount, "Initial state must have exactly two non-zero tiles");
        assertEquals(0, game.getScore(), "Initial score should be zero");
        assertFalse(game.isWon(), "Initially, the player should not have won the game");
        assertFalse(game.isLost(), "Initially, the player should not have lost the game");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        game.setBoardFixture(new int[][]{
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        assertTrue(game.move(Main.Direction.LEFT));
        int[][] board = game.getBoard();

        assertArrayEquals(new int[]{
            4, 2, 0, 0
        }, board[0]);

        assertEquals(4, game.getScore(), "Score should be increased to 4 due to merging two 2 tiles into one 4 tile");
        assertFalse(game.isWon(), "Winning state not achieved after a single merge");
        assertFalse(game.isLost(), "Lost condition not met after a single merge");

        assertFalse(game.move(Main.Direction.LEFT), "Further merge is not possible");
        assertEquals(4, game.getScore(), "Score should remain unchanged as no further merge occurs");

        assertArrayEquals(new int[]{
            4, 2, 0, 0
        }, board[0]);

    }

    @Test
    public void testNoOpMoveNoSpawn() {
        game.setBoardFixture(new int[][]{
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, true);

        assertFalse(game.move(Main.Direction.LEFT));
        int[][] board = game.getBoard();

        assertArrayEquals(new int[]{
            2, 0, 0, 0
        }, board[0]);

        assertEquals(0, game.getScore(), "Score should remain unchanged as no merge occurs");

        assertFalse(game.isWon(), "Winning state not achieved after a no-op move");
        assertFalse(game.isLost(), "Lost condition not met after a no-op move");
    }

    @Test
    public void testWinDetection() {
        game.setBoardFixture(new int[][]{
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        }, false);

        assertTrue(game.isWon());
        assertFalse(game.isLost());
        assertFalse(game.canMove());
        game.move(Main.Direction.LEFT);  // Ensure no further moves possible
    }
}