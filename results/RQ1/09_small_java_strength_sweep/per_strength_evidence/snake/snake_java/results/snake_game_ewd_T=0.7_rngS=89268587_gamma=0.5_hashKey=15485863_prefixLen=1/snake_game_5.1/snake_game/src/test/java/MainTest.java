// src/test/java/MainTest.java

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.SnakeGame snakeGame;

    @BeforeEach
    public void setup() {
        snakeGame = new Main.SnakeGame(5, 5);
    }

    @Test
    public void testMainEntrypoint() {
        // The main method returns normally without throwing any exceptions, doing external I/O, or leaving any state.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
        assertEquals(snakeGame.getScore(), 0, "Expected score should be 0");
    }

    @Test
    public void testDirectionReversalIgnored() {
        snakeGame.changeDirection(Main.Direction.LEFT);   // Ignored as it's opposite to the initial direction (RIGHT)
        snakeGame.move();
        
        assertEquals(snakeGame.getHeadPosition().x, 3, "Expected head position X should be 3");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Expected head position Y should be 2");
        assertEquals(snakeGame.getScore(), 0, "Expected score should be 0");
        assertEquals(snakeGame.getSnakeLength(), 2, "Expected snake length should be 2");
    }

    @Test
    public void testFoodConsumptionAndGrowth() {
        snakeGame.setFoodPosition(2, 3);
        snakeGame.move();   // Move RIGHT, food not consumed
        snakeGame.setFoodPosition(2, 4);
        snakeGame.move();   // Move RIGHT, food consumed

        assertEquals(snakeGame.getHeadPosition().x, 2, "Expected head position X should be 2");
        assertEquals(snakeGame.getHeadPosition().y, 4, "Expected head position Y should be 4");
        assertEquals(snakeGame.getScore(), 1, "Expected score should be 1");
        assertEquals(snakeGame.getSnakeLength(), 3, "Expected snake length should be 3");
    }

    @Test
    public void testOutOfBounds() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Expected head position Y should be 2");
        snakeGame.move(); // Move RIGHT, Head position becomes (2,-2), Game Over due to out of bound

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Expected head position Y should be 2");
        assertEquals(snakeGame.getScore(), 0, "Expected score should be 0");
        assertEquals(snakeGame.getSnakeLength(), 2, "Expected snake length should be 2");
        assertEquals(snakeGame.isGameOver(), true, "Expected game over should be true");

        snakeGame.move(); // Move RIGHT, Game Over remains true, State unchanged

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 2, "Expected head position Y should be 2");
    }

    @Test
    public void testSelfCollision() {
        snakeGame.reset();
        snakeGame.setDirection(Main.Direction.RIGHT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.DOWN);
        snakeGame.move(); // Move DOWN, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.LEFT);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        snakeGame.setDirection(Main.Direction.UP);
        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 0, "Expected head position Y should be 0");
        snakeGame.move(); // Move RIGHT, Head position becomes (2,-2), Game Over due to out of bound

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 0, "Expected head position Y should be 0");
        assertEquals(snakeGame.getScore(), 0, "Expected score should be 0");
        assertEquals(snakeGame.getSnakeLength(), 2, "Expected snake length should be 2");
        assertEquals(snakeGame.isGameOver(), true, "Expected game over should be true");

        snakeGame.move(); // Move RIGHT, Game Over remains true, State unchanged

        assertEquals(snakeGame.getHeadPosition().x, 0, "Expected head position X should be 0");
        assertEquals(snakeGame.getHeadPosition().y, 0, "Expected head position Y should be 0");
    }

    @Test
    public void testSetFoodInvalidPosition() {
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(-1, -1));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(5, 0));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, -5));

        snakeGame.move(); // Move RIGHT, Head position becomes (2,3)
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 3));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(1, 2));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(2, 2));
        assertThrows(IllegalArgumentException.class, () -> snakeGame.setFoodPosition(1, 0));
        assertDoesNotThrow(() -> snakeGame.setFoodPosition(4, 0));
        assertEquals(snakeGame.getFood().x, 4);
        assertEquals(snakeGame.getFood().y, 0);
    }

    // Utility function to assert that no exception is thrown by a runnable block of code
    public static <E extends Throwable> void assertDoesNotThrow(ThrowableExecutable executable)
            throws E {
        executable.execute();
    }

    // Internal interface mimicking JUnit's Executable
    public interface ThrowableExecutable { void execute() throws Throwable;}
}