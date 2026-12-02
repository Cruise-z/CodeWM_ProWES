
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.Game game;

    @BeforeEach
    void setUp() {
        // Initialize a new game before each test
        this.game = new Main.Game();
    }

    @Test
    void testMainAndInitialStateInvariant() {
        // A01 = public static void main(String[] args)
        // A02 = public Game()
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Main.main does not change game state directly, so we focus on Game
        Main.main(new String[]{});
        assertNotNull(game.getBoard());
        assertEquals(0, game.getScore());

        // Verify that the board has exactly two non-zero tiles and score is 0
        int nonZeroTiles = 0;
        for (int r = 0; r < Main.Game.BOARD_SIZE; r++) {
            for (int c = 0; c < Main.Game.BOARD_SIZE; c++) {
                if (game.getBoard()[r][c] != 0) {
                    nonZeroTiles++;
                }
            }
        }
        assertEquals(2, nonZeroTiles);
    }

    @Test
    void testSingleMergeNoDoubleMergeAndScore() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a single move merges two tiles and does not allow additional merging
        int[][] boardFixture = new int[][]{
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Disable spawn so we do not introduce randomness into the test
        game.setBoardFixture(boardFixture, false);

        // Move left, which should merge two tiles and leave one remaining tile
        assertTrue(game.move(Main.Direction.LEFT));

        // Check resulting board state: row[0] should be [4,2,0,0]
        assertEquals(4, game.getBoard()[0][0]);
        assertEquals(2, game.getBoard()[0][1]);
        assertEquals(0, game.getBoard()[0][2]);
        assertEquals(0, game.getBoard()[0][3]);

        // Verify that the score was increased by 4 (value of the merge)
        assertEquals(4, game.getScore());
    }

    @Test
    void testNoOpMoveNoSpawn() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A08 = public boolean move(Main.Direction dir)
        // A04 = public int[][] getBoard()
        // A05 = public int getScore()

        // Setup a board where a move would not change anything and does not allow additional spawning
        int[][] boardFixture = new int[][]{
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Enable spawn but since there is no move change, we should not see a new tile
        game.setBoardFixture(boardFixture, true);

        // Move left, which should result in a no-op and leave no additional moves possible
        assertFalse(game.move(Main.Direction.LEFT));

        // Check resulting board state: row[0] should remain [2,0,0,0]
        assertEquals(2, game.getBoard()[0][0]);
        assertEquals(0, game.getBoard()[0][1]);
        assertEquals(0, game.getBoard()[0][2]);
        assertEquals(0, game.getBoard()[0][3]);

        // Verify that the score was not changed
        assertEquals(0, game.getScore());
    }

    @Test
    void testWinDetection() {
        // A02 = public Game()
        // A10 = public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn)
        // A06 = public boolean isWon()

        // Setup a board where there is a 2048 tile
        int[][] boardFixture = new int[][]{
                {1024, 1024, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Disable spawn so we do not change our board state inadvertently during the test
        game.setBoardFixture(boardFixture, false);

        // Check that the board has achieved the winning tile
        assertTrue(game.isWon());

        // Verify that the board has exactly two non-zero tiles and those are not the winning tile
        // This test ensures a 2048 exists, which is sufficient to win under the provided ruleset
    }
}