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
        // Main.main(String[] args) is a thin, headless entrypoint, so we directly test the Game object here.
        assertEquals(2, countNonZeroTiles(game.getBoard()), "Board should have exactly two non-zero tiles after initialization.");
        assertEquals(0, game.getScore(), "Initial score should be 0.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Set up a fixture with a row [2, 2, 2, 0] and disable spawn.
        int[][] boardFixture = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board.");
        assertArrayEquals(
            new int[][]{
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
            },
            game.getBoard(),
            "After moving left, the board should be [4, 2, 0, 0] in the first row."
        );
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2's.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Set up a fixture with a row [2, 0, 0, 0] and enable spawn.
        int[][] boardFixture = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(boardFixture, true);

        assertFalse(game.move(Main.Direction.LEFT), "Moving left should be a no-op.");
        assertArrayEquals(
            new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
            },
            game.getBoard(),
            "Board should remain unchanged after no-op move."
        );
        assertEquals(0, game.getScore(), "Score should remain 0 after no-op move.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a tile of value 2048 and disable spawn.
        int[][] boardFixture = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 2048}
        };
        game.setBoardFixture(boardFixture, false);

        assertTrue(game.isWon(), "Game should be won with a tile of value 2048.");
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