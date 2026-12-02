import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainAndInitialStateInvariant() {
        // This test ensures that Main.main constructs a Game object with the correct initial state.
        // Since Main.main doesn't return anything and we can't directly test its internal state,
        // we test the state of the Game object it constructs indirectly by creating our own Game object.
        Main.Game game = new Main.Game();

        // Assert that the board has exactly two non-zero tiles
        int nonZeroTileCount = 0;
        for (int[] row : game.getBoard()) {
            for (int cell : row) {
                if (cell != 0) {
                    nonZeroTileCount++;
                }
            }
        }
        assertEquals(2, nonZeroTileCount);

        // Assert that the score is 0
        assertEquals(0, game.getScore());
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        // This test ensures that a single move merges tiles correctly and updates the score accordingly.
        // We use a fixture to set the board to a known state and disable post-move spawning.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 2, 2, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Move left and check the resulting board and score
        assertTrue(game.move(Main.Direction.LEFT));

        int[][] expectedBoardAfterMove = {
            {4, 2, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        // Assert the board after the move
        assertArrayEquals(expectedBoardAfterMove, game.getBoard());

        // Assert the score after the move (score should increase by 4)
        assertEquals(4, game.getScore());
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        // This test ensures that a no-op move does not change the board or score and does not spawn a new tile.
        // We use a fixture to set the board to a known state and enable post-move spawning.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, true);

        // Move left and check the resulting board and score
        assertFalse(game.move(Main.Direction.LEFT));

        // Assert the board remains unchanged
        assertArrayEquals(fixtureBoard, game.getBoard());

        // Assert the score remains unchanged (score should remain 0)
        assertEquals(0, game.getScore());
    }

    @Test
    public void testWinDetection() {
        // This test ensures that the isWon method returns true when a tile with value 2048 exists on the board.
        // We use a fixture to set the board to a known state with a 2048 tile and disable post-move spawning.
        Main.Game game = new Main.Game();
        int[][] fixtureBoard = {
            {2048, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };
        game.setBoardFixture(fixtureBoard, false);

        // Assert that isWon returns true
        assertTrue(game.isWon());
    }
}