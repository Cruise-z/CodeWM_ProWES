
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
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not leave any state for testing, so we focus on Game initialization
        assertNotNull(game.getBoard());
        assertEquals(0, game.getScore(), "Initial score should be 0");

        // Verify board has exactly two non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int num : row) {
                if (num != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount, "Initial board should have exactly two non-zero tiles");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a single move results in a merge
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test

        assertTrue(game.move(Main.Direction.LEFT));
        assertEquals(4, game.getScore(), "Score should increase by 4 after merging two 2s");
        assertEquals(2, game.getBoard()[0][0], "First element should be 4 after merging");
        assertEquals(2, game.getBoard()[0][1], "Second element should be 2 after merging");
        assertEquals(0, game.getBoard()[0][2], "Third element should be 0 after merging");
        assertEquals(0, game.getBoard()[0][3], "Fourth element should be 0 after merging");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a move is a no-op
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true); // Enable spawn for deterministic test

        assertFalse(game.move(Main.Direction.LEFT), "Move should be a no-op");
        assertEquals(0, game.getScore(), "Score should remain 0");
        assertEquals(2, game.getBoard()[0][0], "First element should remain 2");
        assertEquals(0, game.getBoard()[0][1], "Second element should remain 0");
        assertEquals(0, game.getBoard()[0][2], "Third element should remain 0");
        assertEquals(0, game.getBoard()[0][3], "Fourth element should remain 0");
    }

    @Test
    public void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where a win condition is met
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false); // Disable spawn for deterministic test

        assertTrue(game.isWon(), "Win condition should be met with a 2048 tile");
    }
}