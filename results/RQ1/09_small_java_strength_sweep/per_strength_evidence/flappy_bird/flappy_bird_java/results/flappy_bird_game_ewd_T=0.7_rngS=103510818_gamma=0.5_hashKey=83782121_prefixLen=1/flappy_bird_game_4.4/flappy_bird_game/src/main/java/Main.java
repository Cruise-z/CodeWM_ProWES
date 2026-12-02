import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Game {
    private final List<Pipe> pipes;
    private final int PIPE_WIDTH;
    private final int SPEED;
    private final int birdX;  // Fixed x coordinate for the bird
    private int birdY;  // y-coordinate of the bird
    private int vy;     // vertical velocity of the bird
    private int score;  // current game score
    private boolean gameOver;  // flag for if the game is over

    public Game() {
      this.PIPE_WIDTH = 2;
      this.SPEED = 1;
      this.birdX = 5;  // fixed x coordinate for the bird
      this.pipes = new ArrayList<>();
      reset();
    }

    public void reset() {
      this.birdY = 50;
      this.vy = 0;
      this.score = 0;
      this.gameOver = false;
      this.pipes.clear();
    }

    public void flap() {
      this.vy = -5;
    }

    public void tick() {
      tickGravityMove();
      birdY += vy;
      movePipes();
      checkCollision();
      updateScore();
    }

    public int getBirdX() {
      return birdX;
    }

    public int getBirdY() {
      return birdY;
    }

    public int getVy() {
      return vy;
    }

    public int getScore() {
      return score;
    }

    public boolean isGameOver() {
      return gameOver;
    }

    public void addPipeAt(final int x, final int gapStart, final int gapEnd) {
      pipes.add(new Pipe(x, gapStart, gapEnd));
    }

    public int getPipeCount() {
      return pipes.size();
    }

    private void tickGravityMove() {
      vy += 1;  // apply gravity
    }

    private void movePipes() {
      for (final Pipe pipe : pipes) {
        pipe.x -= SPEED;
      }
    }

    private void checkCollision() {
      for (final Pipe pipe : pipes) {
        if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
          if (isInsidePipeX(pipe)) {
            gameOver = true;
            return;  // stop checking if a collision has been found
          }
        }
      }
    }

    private boolean isInsidePipeX(Pipe pipe) {
      return birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1;
    }

    private void updateScore() {
      for (final Pipe pipe : pipes) {
        if (!pipe.scored) {
          if (isPipePastBird(pipe)) {
            score += 1;  // update score
            pipe.scored = true;
          }
        }
      }
    }

    private boolean isPipePastBird(final Pipe pipe) {
      return birdX >= pipe.x + PIPE_WIDTH;
    }

  }

  public static class Pipe {
    int x;          // Left edge x position of the pipe
    int gapStart;   // Lower vertical bound (inclusive) for the pass-through gap
    int gapEnd;     // Upper vertical bound (inclusive) for the pass-through gap
    boolean scored;

    Pipe(final int x, final int gapStart, final int gapEnd) {
      this.x = x;
      this.gapStart = gapStart;
      this.gapEnd = gapEnd;
      this.scored = false;
    }
  }


  public static void main(String[] args) {
    // Main entry-point; does a very brief self-test
    Game game = new Game();
    game.reset();
    if (game.getPipeCount() != 0 ||
        game.getBirdX() != 5  ||
        game.getBirdY() != 50 ||
        game.getVy() != 0 ||
        game.isGameOver() ||
        game.getScore() != 0 ) {
      throw new RuntimeException("Initial setup is broken!");
    }
    System.err.println("Main returns successfully with the correct initialization.");
  }
}