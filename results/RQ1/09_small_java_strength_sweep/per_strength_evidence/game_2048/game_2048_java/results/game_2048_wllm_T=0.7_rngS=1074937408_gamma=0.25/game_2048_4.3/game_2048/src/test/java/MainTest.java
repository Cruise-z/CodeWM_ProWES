
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Game game;

    @BeforeEach
    public void setUp() {
        // Construct a new Game at the start of each test to ensure a clean state
        this.game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        // Main.main does not return anything or change state directly; just confirm the Game class initializes correctly
        Main.main(new String[0]);
        
        // Verify initial state: board has exactly two non-zero tiles and score is 0
        int[][] board = game.getBoard();
        int nonZeroTileCount = (int) Arrays.stream(board)
                                          .flatMapToInt(Arrays::stream)
                                          .filter(tile -> tile != 0)
                                          .count();
        
        assertEquals(2, nonZeroTileCount, "There should be exactly two non-zero tiles on the board.");
        assertEquals(0, game.getScore(), "The score should be 0 at the start of the game.");
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // Use setBoardFixture to create a controlled state: row is [2,2,2,0]
        game.setBoardFixture(new int[][]{{2,2,2,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}}, false);

        // Execute a LEFT move
        boolean moveMade = game.move(Main.Direction.LEFT);
        
        // Verify board after move: row is [4,2,0,0] and score increased by 4
        int[][] boardAfterMove = game.getBoard();
        
        // Check the state of the board
        assertTrue(moveMade, "A valid move should have been made");
        assertArrayEquals(new int[]{4,2,0,0}, boardAfterMove[0], "Row should have compressed and merged into [4,2,0,0]");
        for (int r = 1; r < boardAfterMove.length; r++) {
            assertEquals(0, boardAfterMove[r][0], "Row " + r + " should remain empty except column 0");
            assertEquals(0, boardAfterMove[r][1], "Row " + r + " should remain empty except column 1");
            assertEquals(0, boardAfterMove[r][2], "Row " + r + " should remain empty except column 2");
            assertEquals(0, boardAfterMove[r][3], "Row " + r + " should remain empty except column 3");
        }

        // Check the score
        assertEquals(4, game.getScore(), "Score after merging [2,2,2,0] by LEFT should have increased by 4.");
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // Use setBoardFixture to create a controlled state: row is [2,0,0,0]
        game.setBoardFixture(new int[][]{{2,0,0,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}}, true);

        // Execute a LEFT move
        boolean moveMade = game.move(Main.Direction.LEFT);
        
        // Verify board after move: row is [2,0,0,0] and score unchanged
        int[][] boardAfterMove = game.getBoard();

        // Check the state of the board
        assertFalse(moveMade, "No valid move should have been made as the board state is [2,0,0,0] with ENABLE_POST_MOVE_SPAWN");
        assertArrayEquals(new int[]{2,0,0,0}, boardAfterMove[0], "Row should remain as [2,0,0,0]");
        for (int r = 1; r < boardAfterMove.length; r++) {
            assertEquals(0, boardAfterMove[r][0], "Row " + r + " should remain empty except column 0");
            assertEquals(0, boardAfterMove[r][1], "Row " + r + " should remain empty except column 1");
            assertEquals(0, boardAfterMove[r][2], "Row " + r + " should remain empty except column 2");
            assertEquals(0, boardAfterMove[r][3], "Row " + r + " should remain empty except column 3");
        }

        // Check the score
        assertEquals(0, game.getScore(), "Score after no-op should remain 0");
    }

    @Test
    public void testWinDetection() {
        // Use setBoardFixture to create a controlled state: board has a 2048 tile
        game.setBoardFixture(new int[][]{{1024,2,0,0},{0,2,0,0},{0,0,0,0},{0,0,0,0}}, false);

        // Verify game win condition
        boolean isWon = game.isWon();

        // Check the winning status
        assertTrue(isWon, "A game containing a 2048 tile should result in a won game.");
    }
}