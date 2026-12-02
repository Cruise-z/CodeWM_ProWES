
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntrypoint() {
        // A01 = public static void main(String[] args)
        Exception exception = null;
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            exception = e;
        }
        assertNull(exception, "Main.main did not complete normally without exceptions");
        // Since there is no external IO or side effect to check, this suffices
    }

    @Test
    public void testDirectionReversalIgnored() {
        // A02 = public SnakeGame(int width, int height)
        // A07 = public void changeDirection(Main.Direction direction)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A06 = public boolean isGameOver()
        // A14 = public int getSnakeLength()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        assertEquals(0, game.getScore()); // initial score is 0
        assertEquals(2, game.getSnakeLength()); // initial length is 2

        game.changeDirection(Main.Direction.LEFT); // Ignored: immediate reversal
        game.move();

        assertEquals(0, game.getScore()); // no food consumed
        assertEquals(2, game.getSnakeLength()); // no growth

        assertEquals(false, game.isGameOver()); // game still ongoing
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // new head position is (3, 2)
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        // A02 = public SnakeGame(int width, int height)
        // A09 = public void setFoodPosition(int x, int y)
        // A08 = public void move()
        // A04 = public Main.Point getHeadPosition()
        // A05 = public int getScore()
        // A14 = public int getSnakeLength()
        // A06 = public boolean isGameOver()

        Main.SnakeGame game = new Main.SnakeGame(5, 5);
        game.setFoodPosition(3, 2); // Place food at (3, 2)
        assertEquals(0, game.getScore()); // initial score is 0
        assertEquals(2, game.getSnakeLength()); // initial length is 2

        game.move();

        assertEquals(1, game.getScore()); // food consumed, score is incremented
        assertEquals(3, game.getSnakeLength()); // body grows
        assertEquals(false, game.isGameOver()); // game still ongoing
        assertEquals(new Main.Point(3, 2), game.getHeadPosition()); // new head position is (3, 2)
    }
}