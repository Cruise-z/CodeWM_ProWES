import java.util.ArrayList;
import java.util.List;

class Main {

  public static void main(String[] args) {
    // Starts and returns without reading input or opening a GUI.
    Game game = new Game();
    // Demonstration of basic game mechanics (optional)
    game.addPipeAt(5, 0, 100); // Adding a pipe to demonstrate scoring
    game.flap(); // Flap the bird
    game.tick(); // Apply gravity, bird movement
    game.tick(); // Pipe movement, collision, scoring
    System.out.println("Score after two ticks: " + game.getScore());
  }

  public static class Game {
    private final List<Pipe> pipes;
    private final int birdX;          // Fixed x coordinate of the bird
    private final int PIPE_WIDTH;
    private final int SPEED;

    private int birdY;          // y coordinate of the bird
    private int vy;             // vertical velocity of the bird
    private int score;          // current score
    private boolean gameOver;   // flag indicating if the game is over

    public Game() {
      this.pipes = new ArrayList<>();
      this.PIPE_WIDTH = 2;
      this.SPEED = 1;
      this.birdX = 5;
      this.reset();
    }

    public void reset() {
      this.birdY = 50;
      this.vy = 0;
      this.score = 0;
      this.gameOver = false;
      this.pipes.clear();
    }

    public void flap() {
      this.vy = -5;  // Sets vy to -5 immediately for the next tick processing
    }

    public void tick() {
      this.tickGravityMove();
      this.tickBirdMovement();
      this.tickPipesMovement();
      this.tickCheckCollision();
      this.tickScoreUpdate();
    }

    private void tickGravityMove() {
      this.vy++; // Apply gravity
    }

    private void tickBirdMovement() {
      this.birdY += this.vy; // Bird's vertical position update based on current vertical velocity
    }

    private void tickPipesMovement() {
      for (Pipe pipe : pipes) {
        pipe.x -= SPEED;  // Pipes' horizontal movement to the left by 1 unit per tick
      }
    }

    private void tickCheckCollision() {
      for (Pipe pipe : pipes) {
        if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
          if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH) {
            // Bird is between the pipe's vertical bounds, inclusive, and within pipe's horizontal width, inclusive.
            // Bird is outside the pipe's gap bounds, inclusive.
            this.gameOver = true;
            return;  // No point checking other conditions, bird has hit a pipe
          }
        }
      }
    }

    private void tickScoreUpdate() {
      for (Pipe pipe : pipes) {
        if (!pipe.scored) {
          if (this.birdX == pipe.x + PIPE_WIDTH) {
            // Bird's fixed x position equals the pipe's trailing edge after pipe's horizontal movement
            // Increment the score, and prevent double-scoring the same pipe on subsequent game ticks
            pipe.scored = true;
            this.score++;
          }
        }
      }
    }

    public int getBirdX() {
      return this.birdX;  // Return the bird's fixed x coordinate
    }

    public int getBirdY() {
      return this.birdY;  // Return the bird's current y-coordinate (vertical height)
    }

    public int getVy() {
      return this.vy;     // Return the bird's current vertical velocity
    }

    public int getScore() {
      return this.score;  // Return the current game score
    }

    public boolean isGameOver() {
      return this.gameOver;  // Return the gameOver flag's current status (if the bird has hit a pipe)
    }

    public void addPipeAt(final int x, final int gapStart, final int gapEnd) {
      this.pipes.add(new Pipe(x, gapStart, gapEnd));
      // Add a pipe to the list of pipes with the given parameters for the pipe's left position, and the pipe's safe vertical pass-through gap
    }

    public int getPipeCount() {
      return this.pipes.size();  // Return the count (number) of pipes currently in the list of pipes
    }

    public static class Pipe {
      private final int x;          // Left-edge position (x-coordinate) where the pipe begins horizontally
      private final int gapStart;   // Lower vertical bound (inclusive) for the pipe's safe vertical pass-through gap
      private final int gapEnd;     // Upper vertical bound (inclusive) for the pipe's safe vertical pass-through gap
      private boolean scored;     // Indicates whether this pipe's score has been counted

      public Pipe(final int x, final int gapStart, final int gapEnd) {
        this.x = x;
        this.gapStart = gapStart;
        this.gapEnd = gapEnd;
        this.scored = false;
      }
    }
  }
}