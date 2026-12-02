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
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for testing merge

        assertTrue(game.move(Main.Direction.LEFT), "Moving left should change the board.");
        int[][] expectedBoard = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        assertArrayEquals(expectedBoard, game.getBoard(), "Board state should match after merging.");
        assertEquals(4, game.getScore(), "Score should increase by 4 after one merge.");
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
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for testing spawn behavior

        assertFalse(game.move(Main.Direction.LEFT), "Moving left should not change the board.");
        assertArrayEquals(fixtureBoard, game.getBoard(), "Board state should remain the same.");
        assertEquals(0, game.getScore(), "Score should remain 0.");
    }

    @Test
    public void testWinDetection() {
        // Set up a fixture with a winning condition
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for testing win condition

        assertTrue(game.isWon(), "Game should be won with a 2048 tile on the board.");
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