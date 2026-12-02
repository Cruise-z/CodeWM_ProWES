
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
        assertNotNull(game);
        int[][] board = game.getBoard();
        assertNotNull(board);
        assertEquals(4, board.length);
        assertEquals(4, board[0].length);

        long nonZeroTilesCount = java.util.Arrays.stream(board)
               .flatMapToInt(java.util.Arrays::stream)
               .filter(tile -> tile != 0)
               .count();

        assertEquals(2, nonZeroTilesCount);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] fixtureBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // spawn Disabled

        assertTrue(game.move(Main.Direction.LEFT));
        int[][] mergedBoard = game.getBoard();
        assertNotNull(mergedBoard);
        assertEquals(4, mergedBoard.length);
        assertEquals(4, mergedBoard[0].length);
        assertArrayEquals(new int[]{4, 2, 0, 0}, mergedBoard[0]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, mergedBoard[1]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, mergedBoard[2]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, mergedBoard[3]);
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] fixtureBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // spawn Enabled

        assertFalse(game.move(Main.Direction.LEFT));
        int[][] untouchedBoard = game.getBoard();
        assertNotNull(untouchedBoard);
        assertEquals(4, untouchedBoard.length);
        assertEquals(4, untouchedBoard[0].length);
        assertArrayEquals(new int[]{2, 0, 0, 0}, untouchedBoard[0]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, untouchedBoard[1]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, untouchedBoard[2]);
        assertArrayEquals(new int[]{0, 0, 0, 0}, untouchedBoard[3]);
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        int[][] fixtureBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // spawn Disabled

        assertTrue(game.isWon());
    }
}