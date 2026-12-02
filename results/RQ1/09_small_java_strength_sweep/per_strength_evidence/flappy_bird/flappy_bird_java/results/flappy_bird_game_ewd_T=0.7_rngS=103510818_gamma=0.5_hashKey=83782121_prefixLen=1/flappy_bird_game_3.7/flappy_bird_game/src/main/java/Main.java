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
    private final int birdX; // Fixed x coordinate of the bird
    private int birdY; // y coordinate of the bird
    private int vy; // vertical velocity
    private int score;
    private boolean gameOver;
    private static final int PIPE_WIDTH = 2; // Fixed pipe width
    private static final int SPEED = 1; // Fixed pipe speed

    public Game() {
      this.pipes = new ArrayList<>();
      this.birdX = 5; // Fixed x coordinate of the bird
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
      this.vy = -5; // Sets vy to -5 immediately
    }

    public void tick() {
      this.tickGravityMove(); // Apply gravity
      this.tickBirdMovement(); // Move the bird
      this.tickPipes(); // Move pipes
      this.tickCheckCollision(); // Detect collision
      this.tickScoreUpdate(); // Update score
    }

    private void tickGravityMove() {
      this.vy++; // Apply gravity
    }

    private void tickBirdMovement() {
      this.birdY += this.vy; // Bird vertical movement
    }

    private void tickPipes() {
      for (Pipe pipe : pipes) {
        pipe.x -= SPEED; // Pipe movement to the left
      }
    }

    private void tickCheckCollision() {
      for (Pipe pipe : pipes) {
        if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH - 1 &&
            !(this.birdY >= pipe.gapStart && this.birdY <= pipe.gapEnd)) {
          this.gameOver = true;
        }
      }
    }

    private void tickScoreUpdate() {
      for (Pipe pipe : pipes) {
        if (this.birdX == pipe.x + PIPE_WIDTH - 1 && !pipe.scored) {
          this.score++;
          pipe.scored = true;
        }
      }
    }

    public int getBirdX() {
      return this.birdX; // Fixed x coordinate of the bird
    }

    public int getBirdY() {
      return this.birdY; // Current y coordinate of the bird
    }

    public int getVy() {
      return this.vy; // Current vertical velocity
    }

    public int getScore() {
      return this.score; // Current score
    }

    public boolean isGameOver() {
      return this.gameOver; // Game over status
    }

    public void addPipeAt(int x, int gapStart, int gapEnd) {
      pipes.add(new Pipe(x, gapStart, gapEnd));
    }

    public int getPipeCount() {
      return this.pipes.size(); // Count of pipes
    }
  }

  public static class Pipe {
    int x; // Left edge x coordinate of the pipe
    int gapStart; // Gap starting y coordinate
    int gapEnd; // Gap ending y coordinate
    boolean scored; // Whether the pipe has been scored yet

    public Pipe(int x, int gapStart, int gapEnd) {
      this.x = x;
      this.gapStart = gapStart;
      this.gapEnd = gapEnd;
      this.scored = false;
    }
  }
}