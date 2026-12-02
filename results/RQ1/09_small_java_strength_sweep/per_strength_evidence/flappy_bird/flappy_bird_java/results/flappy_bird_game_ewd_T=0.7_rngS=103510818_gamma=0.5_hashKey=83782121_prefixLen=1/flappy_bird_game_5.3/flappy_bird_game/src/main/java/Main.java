import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Game {
    private final List<Pipe> pipes;
    private final static int PIPE_WIDTH = 2;
    private final static int SPEED = 1;
    private final static int GRAVITY = 1;
    private final static int DEFAULT_BIRD_X = 5;
    private final static int DEFAULT_BIRD_Y = 50;
    private final static int DEFAULT_SCORE = 0;

    private boolean gameOver;
    private int birdX, birdY, vy, score;

    public Game() {
      this.pipes = new ArrayList<>();
      this.reset();
    }

    public void reset() {
      this.birdX = DEFAULT_BIRD_X;
      this.birdY = DEFAULT_BIRD_Y;
      this.vy = 0;
      this.score = DEFAULT_SCORE;
      this.gameOver = false;
      this.pipes.clear();
    }

    public void flap() {
      this.vy = -5;
    }

    public void tick() {
      this.tickGravityMove();
      this.tickBirdMovement();
      this.tickPipes();
      this.tickCheckCollisions();

      if (!gameOver) {
        this.tickScore();
      }
    }

    private void tickGravityMove() {
      this.vy = vy + GRAVITY;
    }

    private void tickBirdMovement() {
      this.birdY = birdY + vy;
    }

    private void tickPipes() {
      for (Pipe pipe : pipes) {
        pipe.x -= SPEED;
      }
    }

    private void tickScore() {
      for (Pipe pipe : pipes) {
        if (!pipe.scored && pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH) {
          this.score += 1;
          pipe.setScored(true);
        }
      }
    }

    private void tickCheckCollisions() {
      for (Pipe pipe : pipes) {
        if ((birdY < pipe.gapStart || birdY > pipe.gapEnd)
          && birdX >= pipe.x 
          && birdX <= pipe.x + PIPE_WIDTH) {
            this.gameOver = true;
            return;
        }
      }
    }

    public int getBirdX() {
      return this.birdX;
    }

    public int getBirdY() {
      return this.birdY;
    }

    public int getVy() {
      return this.vy;
    }

    public int getScore() {
      return this.score;
    }

    public int getPipeCount() {
      return this.pipes.size();
    }

    public boolean isGameOver() {
      return this.gameOver;
    }

    public void addPipeAt(final int x, final int gapStart, final int gapEnd) {
      pipes.add(new Pipe(x, gapStart, gapEnd));
    }

  public static class Pipe {
    int x;
    int gapStart;
    int gapEnd;
    boolean scored;

    Pipe(final int x, final int gapStart, final int gapEnd) {
      this.x = x;
      this.gapStart = gapStart;
      this.gapEnd = gapEnd;
      this.scored = false;
    }

    void setScored(final boolean scored) {
      this.scored = scored;
    }
    }
  }


  public static void main(String[] args) {
    // No input, GUI or network operations here.
    // Just creates a game, makes a few actions, and exits.
    Game game = new Game();
    game.addPipeAt(6, 0, 10); // Example pipe addition, not essential
    game.flap();
    game.tick();
    System.exit(0); // Return normally as specified, exiting the program without further interaction
  }
}