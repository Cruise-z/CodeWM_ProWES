import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Game game;

    @BeforeEach
    public void setUp() {
        game = new Main.Game();
    }

    @Test
    public void testMainAndInitialStateInvariant() {
        int[][] initialBoard = game.getBoard();
        int nonZeroTileCount = (int) Arrays.stream(initialBoard)
                                             .flatMapToInt(Arrays::stream)
                                             .filter(value -> value != 0)
                                             .count();

        assert initialBoard.length == 4 && Arrays.stream(initialBoard).allMatch(arr -> arr.length == 4);
        assert nonZeroTileCount == 2;
        assert game.getScore() == 0;
    }

    @Test
    public void testSingleMergeNoDoubleMergeAndScore() {
        int[][] initialBoard = {
                {2, 2, 2, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        game.setBoardFixture(initialBoard, false);
        game.move(Main.Direction.LEFT);

        int[][] expectedBoard = {
                {4, 2, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        assertArraysEqual(game.getBoard(), expectedBoard);
        assert game.getScore() == 4;
    }

    @Test
    public void testNoOpMoveNoSpawn() {
        int[][] initialBoard = {
                {2, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        game.setBoardFixture(initialBoard, true);
        game.move(Main.Direction.LEFT);

        assertArraysEqual(game.getBoard(), initialBoard);
        assert game.getScore() == 0;
    }

    @Test
    public void testWinDetection() {
        int[][] initialBoard = {
                {2048, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };
        
        game.setBoardFixture(initialBoard, false);
        assert game.isWon();
    }

    private void assertArraysEqual(int[][] actual, int[][] expected) {
        assert actual.length == expected.length;
        for (int r = 0; r < actual.length; r++) {
            assert Arrays.equals(actual[r], expected[r]);
        }
    }
}