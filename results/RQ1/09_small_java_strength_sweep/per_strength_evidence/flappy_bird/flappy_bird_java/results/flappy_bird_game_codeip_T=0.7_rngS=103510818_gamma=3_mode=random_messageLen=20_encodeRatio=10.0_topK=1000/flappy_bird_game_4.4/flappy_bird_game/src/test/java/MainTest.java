// Import necessary classes
import org.junit.jupiter.api.Test;
import java.util.List;

// Define the test class MainTest which extends JUnit's standard functionality
public class MainTest {

    // A01 | Main | public static void main(String[] args) | Starts and returns without reading input or opening a GUI.
    // A02 | Main.Game | public Game() | Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
    // A03 | Main.Game | public void reset() | Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
    // A06 | Main.Game | public int getBirdX() | Returns the fixed bird x coordinate (5).
    // A07 | Main.Game | public int getBirdY() | Returns the current bird y position.
    // A08 | Main.Game | public int getVy() | Returns the current bird vertical velocity.
    // A09 | Main.Game | public int getScore() | Returns the current score.
    // A10 | Main.Game | public boolean isGameOver() | Returns true if a collision has occurred based on inclusive bounds; false otherwise.
    // A12 | Main.Game | public int getPipeCount() | Returns the current number of pipes in the collection.

    // testMainReturnsAndInitialState
    // This test checks:
    //   * Main.main(String[] args) does nothing but returns
    //   * new Game() has the documented initial state and an empty pipe list.
    // Expected: Game has the initial state and no pipes initially.
    @Test
    public void testMainReturnsAndInitialState() {
        Main.main(new String[]{});
        Main.Game game = new Main.Game();

        assert game.getBirdX() == 5;
        assert game.getBirdY() == 50;
        assert game.getVy() == 0;
        assert game.getScore() == 0;
        assert game.isGameOver() == false;
        assert game.getPipeCount() == 0;
    }

    // A02 | Main.Game | public Game() | ...
    // A04 | Main.Game | public void flap() | ...
    // A05 | Main.Game | public void tick() | ...
    // A07 | Main.Game | public int getBirdY() | ...
    // A08 | Main.Game | public int getVy() | ...

    // testFlapPhysics
    // This test checks:
    //   * flap then one tick produces vy = -4 and birdY = 46.
    // Expected: After flap, vy = -5 and after one tick, vy = -4 and birdY = 46.
    @Test
    public void testFlapPhysics() {
        Main.Game game = new Main.Game();

        // Initial flap
        game.flap();
        assert game.getVy() == -5;

        // Process the next frame
        game.tick();

        // Verify velocity and vertical position changes correctly after flap
        assert game.getVy() == -4;
        assert game.getBirdY() == 46;
    }

    // A02 | Main.Game | public Game() | ...
    // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | ...
    // A05 | Main.Game | public void tick() | ...
    // A10 | Main.Game | public boolean isGameOver() | ...
    // A07 | Main.Game | public int getBirdY() | ...
    // A06 | Main.Game | public int getBirdX() | ...

    // testCollisionInclusive
    // This test checks:
    //   * addPipeAt(x=6,gapStart=0, gapEnd=10) then one tick => game is Over.
    // Expected: After adding the pipe and moving the game for one frame, game is Over.
    //           Bird's vertical position (birdY) is 51, which is out of pipe gap.
    //           Bird's horizontal position (birdX) is 5 and overlaps with pipe's edge.
    @Test
    public void testCollisionInclusive() {
        Main.Game game = new Main.Game();

        // Add pipe with gap from 0 to 10 and horizontal position at 6
        game.addPipeAt(6, 0, 10);

        // Process the next frame
        game.tick();

        // Verify collision leads to the end game
        assert game.isGameOver() == true;
        assert game.getBirdX() == 5;
        assert game.getBirdY() == 51; // Bird's vertical position increased after one frame
    }

    // A02 | Main.Game | public Game() | ...
    // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | ...
    // A05 | Main.Game | public void tick() | ...
    // A09 | Main.Game | public int getScore() | ...
    // A10 | Main.Game | public boolean isGameOver() | ...
    // A07 | Main.Game | public int getBirdY() | ...

    // testScoreAfterTrailingEdgeCrosses
    // This test checks:
    //   * addPipeAt(x=5,gapStart=0, gapEnd=100) then two ticks => game score is incremented once and the game is still active.
    // Expected: After adding the pipe and moving the game for two frames, game score is 1 and the game is still active.
    //           Bird's vertical position (birdY) is 53.
    //           Bird's horizontal position (birdX) is 5 and overlaps with pipe's edge.
    //           Pipe's horizontal position (trailing edge) is 3.
    //           Pipe is only counted once toward the player’s score already, thus score won't increment in further frame ticks.
    @Test
    public void testScoreAfterTrailingEdgeCrosses() {
        Main.Game game = new Main.Game();

        // Add pipe with gap from 0 to 100 and horizontal position at 5
        game.addPipeAt(5, 0, 100);

        // Process the next frame
        game.tick();

        // Verify score is still 0 and the game is still active
        assert game.getScore() == 0;
        assert game.isGameOver() == false;
        assert game.getBirdX() == 5;
        assert game.getBirdY() == 51;

        // Process the next frame
        game.tick();

        // Verify score is incremented to 1 and the game is still active
        assert game.getScore() == 1;
        assert game.isGameOver() == false;
        assert game.getBirdX() == 5;
        assert game.getBirdY() == 53;
    }
}