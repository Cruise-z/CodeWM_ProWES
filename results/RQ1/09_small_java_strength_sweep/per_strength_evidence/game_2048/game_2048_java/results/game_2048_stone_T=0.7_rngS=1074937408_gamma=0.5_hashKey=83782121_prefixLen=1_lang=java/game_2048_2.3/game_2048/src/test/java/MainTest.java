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
        // Main.main(String[] args) is a thin, headless entrypoint, so we directly check Game initialization
        int[][] board = game.getBoard();
        int score = game.getScore();

        assertEquals(0, score, "Initial score should be 0.");
        assertEquals(2, countNonZeroTiles(board), "Initial board should have exactly two non-zero tiles.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture where merging is guaranteed
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn

        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board.");
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(new int[][]{{4, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, boardAfterMove, "Board should be [4, 2, 0, 0] after moving left.");
        assertEquals(4, scoreAfterMove, "Score should increase by 4 after merging two 2's.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture where no move is possible
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn

        assertFalse(game.move(Main.Direction.LEFT), "Moving left should not change the board.");
        int[][] boardAfterMove = game.getBoard();
        int scoreAfterMove = game.getScore();

        assertArrayEquals(new int[][]{{2, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, boardAfterMove, "Board should remain unchanged after no-op move.");
        assertEquals(0, scoreAfterMove, "Score should remain 0 after no-op move.");
        assertEquals(2, countNonZeroTiles(boardAfterMove), "No new tile should be spawned.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning tile
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn

        assertTrue(game.isWon(), "Game should be won with a 2048 tile present.");
        assertFalse(game.isLost(), "Game should not be lost when won.");
    }

    private int countNonZeroTiles(int[][] board) {
        int count = 0;
        for (int[] row : board) {
            for (int cell : row) {
                if (cell != 0) {
                    count++;
                }
            }
        }
        return count;
    }
}