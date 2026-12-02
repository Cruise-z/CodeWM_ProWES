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
      this.tickCheckCollision();
      this.tickUpdateScore();
    }

    private void tickGravityMove() {
      this.vy += GRAVITY;
    }

    private void tickBirdMovement() {
      this.birdY += this.vy;
    }

    private void tickPipes() {
      for (final Pipe pipe : pipes) {
        pipe.x -= SPEED;
      }
    }

    private void tickCheckCollision() {
      for (final Pipe pipe : pipes) {
        if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH) {
          if (!(this.birdY >= pipe.gapStart && this.birdY <= pipe.gapEnd)) {
            this.gameOver = true;
            return;
          }
        }
      }
    }

    private void tickUpdateScore() {
      for (final Pipe pipe : pipes) {
        if (!pipe.scored) {
          if (this.birdX >= pipe.x + PIPE_WIDTH) {
            pipe.scored = true;
            if (!gameOver) {
              this.score += 1;
            }
          }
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
      this.pipes.add(new Pipe(x, gapStart, gapEnd));
    }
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
  }

  public static void main(String[] args) {
    // Construct and demonstrate a simple game state transition
    Game game = new Game();
    System.out.println(game.getGameStatus()); // Demonstration of starting state
    game.addPipeAt(6, 0, 10); // Adding a pipe to test collision
    System.out.println(game.getGameStatus()); // Demonstration after adding a pipe

    for (int i = 0; i < 5; ++i) { 
      game.tick();
      System.out.println(game.getGameStatus()); // Demonstration after each tick
    }
    System.exit(0); // Ensuring the program terminates gracefully for demonstration purposes only; not to be done for the actual task.
  }

  public String getGameStatus() {
    StringBuilder status = new StringBuilder("Game Status: ").append("\n");
    status.append(" Bird X: ").append(birdX).append("\n");
    status.append(" Bird Y: ").append(birdY).append("\n");
    status.append(" Velocity: ").append(vy).append("\n");
    status.append(" Score: ").append(score).append("\n");
    status.append(" Pipes: ").append(pipes.size()).append("\n");

    for (final Pipe pipe : pipes) {
      status.append(" Pipe X: ").append(pipe.x)
          .append("; Gap [").append(pipe.gapStart)
          .append("-").append(pipe.gapEnd)
          .append("]; Scored: ").append(pipe.scored).append("\n");
    }

    if (isGameOver()) {
      status.append("GAME OVER\n");
    } else {
      status.append("Still In Play\n");
    }
    return status.toString();
  }
}