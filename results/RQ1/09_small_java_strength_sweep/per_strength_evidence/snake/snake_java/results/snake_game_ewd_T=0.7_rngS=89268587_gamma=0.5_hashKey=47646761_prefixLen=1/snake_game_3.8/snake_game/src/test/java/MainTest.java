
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
        // Since there is no external IO or side effect to check, we just verify that it runs without exceptions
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
        game.changeDirection(Main.Direction.LEFT);  // This should be ignored
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head position should be (3, 2) on a 5×5 grid");
        assertEquals(0, game.getScore(), "Score should be 0");
        assertFalse(game.isGameOver(), "Game should continue, not be over");
        assertEquals(2, game.getSnakeLength(), "Snake length should be 2");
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
        game.setFoodPosition(3, 2);
        game.move();

        assertEquals(new Main.Point(3, 2), game.getHeadPosition(), "After move(), head position should be (3, 2) where food is located");
        assertEquals(1, game.getScore(), "Score should be 1 as the snake ate the food");
        assertEquals(3, game.getSnakeLength(), "Snake length should increase by 1 to 3");
        assertFalse(game.isGameOver(), "Game should continue, not be over");
    }
}