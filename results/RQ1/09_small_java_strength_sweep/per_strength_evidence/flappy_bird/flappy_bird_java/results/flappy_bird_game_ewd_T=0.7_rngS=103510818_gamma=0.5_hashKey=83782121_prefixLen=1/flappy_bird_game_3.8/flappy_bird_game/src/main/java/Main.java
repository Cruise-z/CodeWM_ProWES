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
          // Bird is within the horizontal boundaries of the pipe
          if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
            // Bird is outside the vertical gap
            this.gameOver = true;
            return;
          }
        }
      }
    }

    private void tickScoreUpdate() {
      if (this.gameOver) return;  // No scoring if the game is over
      for (Pipe pipe : pipes) {
        if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
          // Pipe's trailing edge has crossed the bird
          this.score++;
          pipe.scored = true;
        }
      }
    }

    public int getBirdX() {
      return this.birdX;  // Always 5, fixed x coordinate
    }

    public int getBirdY() {
      return this.birdY;  // Current y coordinate of the bird
    }

    public int getVy() {
      return this.vy;     // Current vertical velocity
    }

    public int getScore() {
      return this.score;  // Current score
    }

    public boolean isGameOver() {
      return this.gameOver;  // Game over flag
    }

    public void addPipeAt(int x, int gapStart, int gapEnd) {
      pipes.add(new Pipe(x, gapStart, gapEnd));
    }

    public int getPipeCount() {
      return this.pipes.size();  // Count of pipes
    }

    public static class Pipe {
      public int x;          // Left edge x coordinate of the pipe
      public int gapStart;   // Gap starting y coordinate
      public int gapEnd;     // Gap ending y coordinate
      public boolean scored;   // Whether this pipe has been scored

      public Pipe(int x, int gapStart, int gapEnd) {
        this.x = x;
        this.gapStart = gapStart;
        this.gapEnd = gapEnd;
        this.scored = false;
      }
    }
  }
}