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
      this.birdY += this.vy; // Move the bird
    }

    private void tickPipesMovement() {
      for (Pipe pipe : pipes) {
        pipe.x -= SPEED; // Move pipes to the left
      }
    }

    private void tickCheckCollision() {
      for (Pipe pipe : pipes) {
        if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH - 1) {
          // Bird is within pipe's horizontal boundary
          if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
            // Bird is outside the pipe's vertical gap
            this.gameOver = true;
            return;
          }
        }
      }
    }

    private void tickScoreUpdate() {
      for (Pipe pipe : pipes) {
        if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
          this.score++;
          pipe.scored = true;
        }
      }
    }

    public int getBirdX() {
      return this.birdX;  // Always returns 5, fixed x coordinate of the bird
    }

    public int getBirdY() {
      return this.birdY;  // Returns the current bird y position
    }

    public int getVy() {
      return this.vy;     // Returns the current bird vertical velocity
    }

    public int getScore() {
      return this.score;  // Returns the current score
    }

    public boolean isGameOver() {
      return this.gameOver;  // Returns true if a collision has occurred; otherwise, returns false
    }

    public void addPipeAt(int x, int gapStart, int gapEnd) {
      this.pipes.add(new Pipe(x, gapStart, gapEnd));
      // Adds a pipe to the list of pipes with the given parameters
    }

    public int getPipeCount() {
      return this.pipes.size();  // Returns the count of pipes
    }

    public static class Pipe {
      private final int x;          // Left edge x coordinate of the pipe
      private final int gapStart;   // Lower vertical bound (inclusive) for the pipe's gap
      private final int gapEnd;     // Upper vertical bound (inclusive) for the pipe's gap
      private boolean scored;

      public Pipe(int x, int gapStart, int gapEnd) {
        this.x = x;
        this.gapStart = gapStart;
        this.gapEnd = gapEnd;
        this.scored = false;
      }
    }
  }
}