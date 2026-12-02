
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testRowWinHorizontally() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(10);

        // Calls
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertTrue(game.play(1, 0));
        Assertions.assertTrue(game.play(0, 1));
        Assertions.assertTrue(game.play(1, 1));
        Assertions.assertTrue(game.play(0, 2));
        Assertions.assertTrue(game.play(1, 2));
        Assertions.assertTrue(game.play(0, 3));
        Assertions.assertTrue(game.play(1, 3));
        Assertions.assertTrue(game.play(0, 4));

        // Expected
        Assertions.assertEquals(Character.valueOf('X'), game.getWinner());
        Assertions.assertFalse(game.isDraw());
        Assertions.assertEquals(9, game.getHistorySize());
        Assertions.assertEquals('X', game.getCell(0, 0));
        Assertions.assertEquals('X', game.getCell(0, 1));
        Assertions.assertEquals('X', game.getCell(0, 2));
        Assertions.assertEquals('X', game.getCell(0, 3));
        Assertions.assertEquals('X', game.getCell(0, 4));
    }

    @Test
    public void testInvalidMoveInvariance() {
        // Fixture
        Main.CaroGame game = new Main.CaroGame(3);

        // Calls
        Assertions.assertTrue(game.play(0, 0));
        Assertions.assertFalse(game.play(0, 0));

        // Expected
        Assertions.assertEquals('O', game.getCurrentPlayer());
        Assertions.assertEquals(1, game.getHistorySize());
        Assertions.assertEquals('X', game.getCell(0, 0));
        Assertions.assertNull(game.getWinner());
    }

    @Test
    public void testMainEntrypoint() {
        // Fixture
        // No specific setup needed

        // Calls
        Main.main(new String[0]);

        // Expected: No exception, no observable persistent state
        // This test is a no-op assertion that ensures the main method runs without issues
        Assertions.assertTrue(true); // Placeholder, as the main method itself should not throw exceptions
    }
}